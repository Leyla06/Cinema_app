package com.example.android109_jetpackcompose.data.remote.dto

data class VideoResponse(
    val results: List<VideoResult>
)
data class VideoResult(
    val key: String,
    val name: String,
    val site: String,
    val type: String
)