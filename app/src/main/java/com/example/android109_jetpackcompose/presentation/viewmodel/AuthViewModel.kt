package com.example.android109_jetpackcompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.android109_jetpackcompose.data.repository.AuthRepositoryImpl
import com.example.android109_jetpackcompose.domain.repository.AuthRepository
import com.example.android109_jetpackcompose.domain.usecase.auth.LoginUseCase
import com.example.android109_jetpackcompose.domain.usecase.auth.RegisterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel: ViewModel() {
    private val repository = AuthRepositoryImpl()
    private val loginUseCase =
        LoginUseCase(repository)
    private val registerUseCase =
        RegisterUseCase(repository)
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _errorMessage = MutableStateFlow("")
    val errorMessage: StateFlow<String> = _errorMessage

    fun register(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        _isLoading.value = true
        registerUseCase(
            email,
            password,
            onSuccess = {
                _isLoading.value = false
                onSuccess()
            },
            onError = {
                _isLoading.value = false
                _errorMessage.value = it
            }
        )
    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        _isLoading.value = true
        loginUseCase(
            email,
            password,
            onSuccess = {
                _isLoading.value = false
                onSuccess()
            },
            onError = {
                _isLoading.value = false
                _errorMessage.value = it
            }
        )
    }
    fun isUserLoggedIn(): Boolean {
        return repository.getCurrentUserId() != null
    }

    fun logout() {
        repository.logout()
    }
    fun clearError() {
        _errorMessage.value = ""
    }
}