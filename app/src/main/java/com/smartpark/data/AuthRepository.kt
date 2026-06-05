package com.smartpark.data

import com.smartpark.data.api.SmartParkApi
import com.smartpark.data.model.LoginRequest
import com.smartpark.data.model.RegisterRequest
import com.smartpark.data.model.UserDto
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.serialization.json.Json
import retrofit2.HttpException

@Singleton
class AuthRepository @Inject constructor(
    private val api: SmartParkApi,
    private val tokenStore: TokenStore,
    private val json: Json
) {
    suspend fun login(phone: String, password: String): Result<UserSession> = runCatching {
        val response = api.login(LoginRequest(phone = phone, password = password))
        val session = UserSession(
            token = response.token.accessToken,
            userId = response.user.id,
            phone = response.user.phone,
            fullName = response.user.fullName,
            role = response.user.role
        )
        tokenStore.save(session)
        session
    }.recoverCatching { throwable -> throw mapError(throwable) }

    suspend fun register(phone: String, password: String, fullName: String): Result<UserDto> =
        runCatching {
            api.register(RegisterRequest(phone = phone, password = password, fullName = fullName))
        }.recoverCatching { throwable -> throw mapError(throwable) }

    suspend fun logout() {
        tokenStore.clear()
    }

    private fun mapError(t: Throwable): Throwable {
        if (t is HttpException) {
            val raw = t.response()?.errorBody()?.string().orEmpty()
            val detail = runCatching {
                json.decodeFromString(
                    com.smartpark.data.model.ApiError.serializer(),
                    raw
                ).detail
            }.getOrNull()
            val msg = when (t.code()) {
                401 -> detail ?: "Telefon yoki parol noto'g'ri"
                409 -> detail ?: "Bu telefon raqam allaqachon ro'yxatdan o'tgan"
                422 -> detail ?: "Noto'g'ri ma'lumot"
                else -> detail ?: "Server xatosi (${t.code()})"
            }
            return IllegalStateException(msg)
        }
        return t
    }
}
