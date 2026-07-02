package com.mohammadsml.bkmp.auth.data.network

import com.mohammadsml.bkmp.auth.data.network.model.TokenResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.forms.FormDataContent
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.Parameters

class AuthApi(private val client: HttpClient) {

    suspend fun login(username: String, password: String): TokenResponseDto {
        // آدرس لوکال هاست یا سرور رو اینجا قرار می‌دیم
        // نکته: برای تست روی شبیه‌ساز اندروید لوکال هاست معمولاً 10.0.2.2 است
        return client.post("http://localhost:8080/oauth/token") {
            setBody(
                FormDataContent(Parameters.build {
                    append("grant_type", "password")
                    append("username", username)
                    append("password", password)
                    // اگر کلاینت آیدی و سکرت هم نیاز هست اینجا اضافه میشه:
                    // append("client_id", "your_client_id")
                })
            )
        }.body()
    }
}