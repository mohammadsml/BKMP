package com.mohammadsml.bkmp.auth.domain.usecase

import com.mohammadsml.bkmp.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class ObserveAuthStateUseCase(private val repository: AuthRepository) {

    operator fun invoke(): Flow<Boolean> {
        return repository.observeAuthState()
    }
}