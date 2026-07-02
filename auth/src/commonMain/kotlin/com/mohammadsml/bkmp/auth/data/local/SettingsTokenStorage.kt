package com.mohammadsml.bkmp.auth.data.local

import com.russhwolf.settings.Settings

// کلاس Settings توسط Koin از لایه‌های پلتفرم (اندروید/iOS) به اینجا تزریق خواهد شد
class SettingsTokenStorage(private val settings: Settings) : TokenStorage {

    companion object {
        private const val KEY_ACCESS_TOKEN = "auth_access_token"
        private const val KEY_REFRESH_TOKEN = "auth_refresh_token"
    }

    override suspend fun saveToken(accessToken: String, refreshToken: String) {
        // توکن‌ها با امنیت بالا در دستگاه ذخیره می‌شوند
        settings.putString(KEY_ACCESS_TOKEN, accessToken)
        settings.putString(KEY_REFRESH_TOKEN, refreshToken)
    }

    override suspend fun getAccessToken(): String? {
        // اگر توکنی نبود null برمی‌گرداند
        return settings.getStringOrNull(KEY_ACCESS_TOKEN)
    }

    override suspend fun getRefreshToken(): String? {
        return settings.getStringOrNull(KEY_REFRESH_TOKEN)
    }

    override suspend fun clearTokens() {
        // زمان لاگ‌اوت باید ردپای توکن‌ها کاملاً پاک شود
        settings.remove(KEY_ACCESS_TOKEN)
        settings.remove(KEY_REFRESH_TOKEN)
    }
}