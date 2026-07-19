package com.mohammadsml.bkmp.core.network.di

import com.mohammadsml.bkmp.core.network.AuthTokenProvider
import com.mohammadsml.bkmp.core.network.RefreshTokenResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.forms.FormDataContent
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.Parameters
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val coreNetworkModule = module {

    // کلاینت را به صورت single می‌سازیم تا یک‌بار ساخته شود
    single {
        // دریافت اینترفیس از Koin (که بعداً پیاده‌سازی‌اش را پاس می‌دهیم)
        val tokenProvider: AuthTokenProvider = get()

        HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }

            install(Auth) {
                bearer {
                    // ۱. تزریق اتوماتیک توکن به هدر تمام ریکوئست‌ها
                    loadTokens {
                        val accessToken = tokenProvider.getAccessToken()
                        val refreshToken = tokenProvider.getRefreshToken()
                        if (accessToken != null && refreshToken != null) {
                            BearerTokens(accessToken, refreshToken)
                        } else {
                            null
                        }
                    }

                    // ۲. مدیریت خودکار ارور 401 (منقضی شدن توکن)
                    refreshTokens {
                        val currentRefreshToken = tokenProvider.getRefreshToken() ?: return@refreshTokens null

                        try {
                            // ساخت کلاینت خام برای جلوگیری از حلقه بی‌نهایت 401
                            val refreshClient = HttpClient {
                                install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
                            }

                            // درخواست رفرش توکن به سرور
                            val response = refreshClient.post("http://localhost:8080/oauth/token") {
                                setBody(
                                    FormDataContent(Parameters.build {
                                        append("grant_type", "refresh_token")
                                        append("refresh_token", currentRefreshToken)
                                    })
                                )
                            }.body<RefreshTokenResponse>()

                            // ذخیره توکن‌های جدید
                            tokenProvider.saveTokens(response.accessToken, response.refreshToken)

                            BearerTokens(response.accessToken, response.refreshToken)

                        } catch (e: Exception) {
                            // اگر رفرش توکن هم منقضی شده بود
                            tokenProvider.clearTokens()
                            null
                        }
                    }
                }
            }
        }
    }
}