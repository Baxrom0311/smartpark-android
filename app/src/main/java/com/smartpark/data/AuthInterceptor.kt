package com.smartpark.data

import javax.inject.Inject
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

/**
 * Adds Authorization: Bearer <token> to outgoing requests, except auth endpoints
 * (register / login). Reads the token from [TokenStore] synchronously via runBlocking
 * because OkHttp interceptors are blocking by contract; the read is a small disk op.
 */
class AuthInterceptor @Inject constructor(
    private val tokenStore: TokenStore
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val path = original.url.encodedPath
        val isAuthEndpoint = path.endsWith("/api/auth/login") ||
            path.endsWith("/api/auth/register")

        if (isAuthEndpoint) {
            return chain.proceed(original)
        }

        val token = runBlocking { tokenStore.currentToken() }
        val request = if (!token.isNullOrBlank()) {
            original.newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            original
        }
        return chain.proceed(request)
    }
}
