package com.smartpark.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TokenResponse(
    @SerialName("token") val token: TokenData,
    @SerialName("user") val user: UserDto
)

@Serializable
data class TokenData(
    @SerialName("access_token") val accessToken: String,
    @SerialName("token_type") val tokenType: String = "bearer",
    @SerialName("expires_in") val expiresIn: Int = 0
)

@Serializable
data class UserDto(
    val id: Int,
    val phone: String,
    @SerialName("full_name") val fullName: String,
    val role: String,
    @SerialName("is_active") val isActive: Boolean = true
)

@Serializable
data class LoginRequest(
    val phone: String,
    val password: String
)

@Serializable
data class RegisterRequest(
    val phone: String,
    val password: String,
    @SerialName("full_name") val fullName: String
)

@Serializable
data class ApiError(
    val detail: String? = null
)
