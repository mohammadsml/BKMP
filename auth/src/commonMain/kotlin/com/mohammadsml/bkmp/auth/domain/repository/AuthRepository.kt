package com.mohammadsml.bkmp.auth.domain.repository

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    // فقط وضعیت موفقیت یا شکست لاگین برمی‌گردد، خود توکن در لایه دیتا مدیریت و ذخیره می‌شود
    suspend fun login(username: String, password: String): Result<Unit>

    // خروج و پاکسازی توکن‌ها
    suspend fun logout()

    // مشاهده زنده وضعیت نشست (آیا کاربر لاگین است یا توکنش منقضی شده؟)
    fun observeAuthState(): Flow<Boolean>
}