package com.example.android109_jetpackcompose.domain.usecase.auth
import com.example.android109_jetpackcompose.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository
) {
    operator fun invoke(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        authRepository.login(
            email,
            password,
            onSuccess,
            onError
        )
    }
}