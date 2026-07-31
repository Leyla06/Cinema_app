package com.example.android109_jetpackcompose.data.remote.dto

import com.example.android109_jetpackcompose.data.model.MovieModel

data class MovieResponse(
    val page: Int,
    val results: List<MovieModel>
)