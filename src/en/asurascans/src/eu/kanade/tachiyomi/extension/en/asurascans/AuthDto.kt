package eu.kanade.tachiyomi.extension.en.asurascans

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class RefreshTokenDto(
    @SerialName("refresh_token") val refreshToken: String,
)

@Serializable
class SessionDto(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,
    @SerialName("expires_at") val expiresAt: String,
)
