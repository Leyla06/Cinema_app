package com.example.android109_jetpackcompose.domain.usecase.movie

import com.example.android109_jetpackcompose.domain.repository.MovieRepository

class GetTrendingMovieUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke() = repository.getTrendingMovies()
}