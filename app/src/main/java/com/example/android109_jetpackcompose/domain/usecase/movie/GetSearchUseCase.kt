package com.example.android109_jetpackcompose.domain.usecase.movie

import com.example.android109_jetpackcompose.domain.repository.MovieRepository

class GetSearchUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(query: String) = repository.searchMovies(query)
}