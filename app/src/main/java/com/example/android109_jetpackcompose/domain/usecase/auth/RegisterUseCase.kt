package com.example.android109_jetpackcompose.domain.usecase.auth

import com.example.android109_jetpackcompose.domain.repository.AuthRepository

class RegisterUseCase (
    private val authRepository: AuthRepository
){
    operator fun invoke(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        authRepository.register(
            email,
            password,
            onSuccess,
            onError
        )
    }
}