package com.example.android109_jetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class MovieDetailsModel(
    val id: Int = 0,
    val title: String = "",
    val overview: String = "",
    @SerializedName("poster_path")
    val posterPath: String? = null,
    @SerializedName("backdrop_path")
    val backdropPath: String? = null,
    @SerializedName("vote_average")
    val voteAverage: Double = 0.0,
    val genres: List<GenreModel> = emptyList(),
    val runtime: Int = 0,
    @SerializedName("release_date")
    val releaseDate: String = "",
    val cast: List<String> = emptyList()
)
