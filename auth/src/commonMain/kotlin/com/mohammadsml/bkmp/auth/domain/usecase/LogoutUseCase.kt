package com.mohammadsml.bkmp.auth.domain.usecase

import com.mohammadsml.bkmp.auth.domain.repository.AuthRepository

class LogoutUseCase(private val repository: AuthRepository) {

    suspend operator fun invoke() {
        repository.logout()
    }
}