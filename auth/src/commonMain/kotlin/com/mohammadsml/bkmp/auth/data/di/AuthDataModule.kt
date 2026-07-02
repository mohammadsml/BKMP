package com.mohammadsml.bkmp.auth.data.di

import com.mohammadsml.bkmp.auth.data.local.SettingsTokenStorage
import com.mohammadsml.bkmp.auth.data.local.TokenStorage
import com.mohammadsml.bkmp.auth.data.network.AuthApi
import com.mohammadsml.bkmp.auth.data.repository.AuthRepositoryImpl
import com.mohammadsml.bkmp.auth.domain.repository.AuthRepository
import org.koin.dsl.module

val authDataModule = module {

    // ۱. تزریق کلاس شبکه (هر بار که نیاز بود یک نمونه جدید ساخته شود)
    // نکته: HttpClient اصلی بعداً از ماژول Core به کل اپلیکیشن تزریق می‌شود
    factory { AuthApi(client = get()) }

    // ۲. تزریق ذخیره‌ساز لوکال به عنوان یک نمونه تکی (Singleton)
    // چون نیازی نیست برای تنظیمات دستگاه هر بار شیء جدیدی بسازیم
    single<TokenStorage> { SettingsTokenStorage(settings = get()) }

    // ۳. تزریق ریپازیتوری
    // اینجا به Koin می‌گوییم هر وقت کسی AuthRepository خواست، تو AuthRepositoryImpl را با وابستگی‌هایش بساز و بده
    single<AuthRepository> {
        AuthRepositoryImpl(
            api = get(),
            tokenStorage = get()
        )
    }
}