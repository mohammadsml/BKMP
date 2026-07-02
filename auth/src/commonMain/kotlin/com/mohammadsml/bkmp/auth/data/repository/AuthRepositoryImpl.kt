package com.mohammadsml.bkmp.auth.data.repository

import com.mohammadsml.bkmp.auth.data.local.TokenStorage
import com.mohammadsml.bkmp.auth.data.network.AuthApi
import com.mohammadsml.bkmp.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthRepositoryImpl(
    private val api: AuthApi,
    private val tokenStorage: TokenStorage
) : AuthRepository {

    // یک متغیر زنده (StateFlow) برای نگهداری وضعیت لاگین بودن یا نبودن کاربر
    private val _authState = MutableStateFlow(false)

    override suspend fun login(username: String, password: String): Result<Unit> {
        return try {
            // ۱. درخواست به سرور و دریافت DTO
            val response = api.login(username, password)

            // ۲. ذخیره امن توکن‌ها در گوشی
            tokenStorage.saveToken(
                accessToken = response.accessToken,
                refreshToken = response.refreshToken
            )

            // ۳. آپدیت کردن وضعیت نشست به "لاگین شده" (تا گراف ناوبری و بقیه جاها آپدیت بشن)
            _authState.value = true

            // ۴. برگرداندن موفقیت به لایه بیزنس
            Result.success(Unit)
        } catch (e: Exception) {
            // اگر خطای شبکه رخ داد یا سرور ارور داد، خطا را به صورت ایمن برمی‌گردانیم
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        // پاک کردن توکن‌ها از حافظه
        tokenStorage.clearTokens()
        // تغییر وضعیت به "خارج شده"
        _authState.value = false
    }

    override fun observeAuthState(): Flow<Boolean> {
        return _authState.asStateFlow()
    }
}