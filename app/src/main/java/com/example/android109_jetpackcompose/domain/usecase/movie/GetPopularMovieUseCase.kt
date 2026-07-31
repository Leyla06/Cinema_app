package com.example.android109_jetpackcompose.domain.usecase.movie

import com.example.android109_jetpackcompose.domain.repository.MovieRepository

class GetPopularMovieUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke() = repository.getPopularMovies()
}