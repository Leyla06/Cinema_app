package com.example.android109_jetpackcompose.model.auth

import com.google.gson.annotations.SerializedName

data class AccountResponse(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("username")
    val username: String,
    @SerializedName("avatar")
    val avatar: Avatar
)

data class Avatar(
    @SerializedName("tmdb")
    val tmdb: TmdbAvatar
)

data class TmdbAvatar(
    @SerializedName("avatar_path")
    val avatarPath: String?
)