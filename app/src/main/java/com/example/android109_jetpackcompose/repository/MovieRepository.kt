package com.example.android109_jetpackcompose.repository

import com.example.android109_jetpackcompose.api.RetrofitInstance
import com.example.android109_jetpackcompose.model.GenreResponse
import com.example.android109_jetpackcompose.model.MovieDetailsModel
import com.example.android109_jetpackcompose.model.MovieResponse
import com.example.android109_jetpackcompose.model.VideoResponse

class MovieRepository {
    suspend fun getTrendingMovies(): MovieResponse {
        return RetrofitInstance.api.getTrendingMovies()
    }
    suspend fun getPopularMovies(): MovieResponse {
        return RetrofitInstance.api.getPopularMovies()
    }
    suspend fun getMovieGenres(): GenreResponse {
        return RetrofitInstance.api.getMovieGenres()
    }
    suspend fun getMovieDetails(movieId: Int): MovieDetailsModel {
        return RetrofitInstance.api.getMovieDetails(movieId)
    }
    suspend fun getMovieVideos(movieId: Int): VideoResponse {
        return RetrofitInstance.api.getMovieVideos(movieId)
    }
}