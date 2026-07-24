package com.example.android109_jetpackcompose.repository

import com.example.android109_jetpackcompose.api.RetrofitInstance
import com.example.android109_jetpackcompose.model.auth.AccountResponse
import com.example.android109_jetpackcompose.model.auth.RequestTokenResponse
import com.example.android109_jetpackcompose.model.auth.SessionRequest
import com.example.android109_jetpackcompose.model.auth.SessionResponse
import com.google.firebase.auth.FirebaseAuth

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    fun register(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onError(it.message ?: "Register failed")
            }
    }
    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onError(it.message ?: "Login failed")
            }
    }
    fun logout() {
        auth.signOut()
    }
    fun currentUser() = auth.currentUser
}