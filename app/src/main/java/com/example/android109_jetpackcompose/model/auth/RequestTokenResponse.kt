package com.example.android109_jetpackcompose.model.auth

import com.google.gson.annotations.SerializedName

data class RequestTokenResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("expires_at")
    val expiresAt: String,
    @SerializedName("request_token")
    val requestToken: String
)