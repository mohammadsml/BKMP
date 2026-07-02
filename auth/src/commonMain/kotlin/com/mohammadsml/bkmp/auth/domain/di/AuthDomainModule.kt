package com.mohammadsml.bkmp.auth.domain.di

import com.mohammadsml.bkmp.auth.domain.usecase.LoginUseCase
import com.mohammadsml.bkmp.auth.domain.usecase.LogoutUseCase
import com.mohammadsml.bkmp.auth.domain.usecase.ObserveAuthStateUseCase
import org.koin.dsl.module

val authDomainModule = module {
    factory { LoginUseCase(repository = get()) }
    factory { LogoutUseCase(repository = get()) }
    factory { ObserveAuthStateUseCase(repository = get()) }
}