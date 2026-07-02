package com.mohammadsml.bkmp.auth.domain.model

data class AuthToken(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Int
)