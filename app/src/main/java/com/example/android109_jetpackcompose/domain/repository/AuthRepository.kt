package com.example.android109_jetpackcompose.domain.repository

import com.google.firebase.auth.FirebaseAuth

interface AuthRepository {
    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )
    fun register(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )
    fun logout()
    fun getCurrentUserId(): String?
}