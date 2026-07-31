package com.example.android109_jetpackcompose.domain.repository

import com.example.android109_jetpackcompose.data.remote.api.RetrofitInstance
import com.example.android109_jetpackcompose.data.remote.dto.GenreResponse
import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.data.model.MovieModel
import com.example.android109_jetpackcompose.data.remote.dto.MovieResponse
import com.example.android109_jetpackcompose.data.remote.dto.VideoResponse

interface MovieRepository {
    suspend fun getTrendingMovies(): MovieResponse
    suspend fun getPopularMovies(): MovieResponse
    suspend fun searchMovies(query:String): List<MovieModel>
    suspend fun getMovieDetails(id:Int): MovieDetailsModel
    suspend fun getGenres(): GenreResponse
    suspend fun getTrailer(id:Int): String
}