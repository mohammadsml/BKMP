package com.mohammadsml.bkmp.auth.data.local

interface TokenStorage {
    suspend fun saveToken(accessToken: String, refreshToken: String)
    suspend fun getAccessToken(): String?
    suspend fun getRefreshToken(): String?
    suspend fun clearTokens()
}