package com.example.android109_jetpackcompose.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android109_jetpackcompose.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel: ViewModel() {
    private val repository = AuthRepository()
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
        repository.register(
            email = email,
            password = password,
            onSuccess = {
                _isLoading.value = false
                onSuccess()
            },
            onError = { error ->
                _isLoading.value = false
                _errorMessage.value = error
            }
        )
    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        _isLoading.value = true
        repository.login(
            email = email,
            password = password,
            onSuccess = {
                _isLoading.value = false
                onSuccess()
            },
            onError = { error ->
                _isLoading.value = false
                _errorMessage.value = error
            }
        )
    }
    fun isUserLoggedIn(): Boolean {
        return repository.currentUser() != null
    }

    fun logout() {
        repository.logout()
    }
    fun clearError() {
        _errorMessage.value = ""
    }
}