package com.example.android109_jetpackcompose.data.repository

import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.data.model.MovieModel
import com.example.android109_jetpackcompose.data.remote.api.MovieApi
import com.example.android109_jetpackcompose.data.remote.api.RetrofitInstance
import com.example.android109_jetpackcompose.data.remote.dto.GenreResponse
import com.example.android109_jetpackcompose.data.remote.dto.MovieResponse
import com.example.android109_jetpackcompose.domain.repository.MovieRepository

class MovieRepositoryImpl(
    private val api: MovieApi = RetrofitInstance.api): MovieRepository {
    override suspend fun getTrendingMovies(): MovieResponse {
        return api.getTrendingMovies()
    }

    override suspend fun getPopularMovies(): MovieResponse {
        return api.getPopularMovies()
    }

    override suspend fun searchMovies(query: String): List<MovieModel> {
        return api.searchMovies(query).results
    }

    override suspend fun getMovieDetails(id: Int): MovieDetailsModel {
        return api.getMovieDetails(id)
    }

    override suspend fun getGenres(): GenreResponse {
        return api.getMovieGenres()
    }

    override suspend fun getTrailer(id: Int): String {
        return api.getMovieVideos(id).results.firstOrNull()?.key ?: ""
    }

}