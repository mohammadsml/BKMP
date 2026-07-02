package com.mohammadsml.bkmp.auth.domain.usecase

import com.mohammadsml.bkmp.auth.domain.repository.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): Result<Unit> {
        // ۱. اعتبارسنجی‌های محلی بدون درگیری شبکه
        if (username.isBlank()) {
            return Result.failure(IllegalArgumentException("نام کاربری نمی‌تواند خالی باشد"))
        }

        if (password.length < 6) {
            return Result.failure(IllegalArgumentException("رمز عبور باید حداقل ۶ کاراکتر باشد"))
        }

        // ۲. ارسال درخواست به لایه دیتا
        return repository.login(username, password)
    }
}