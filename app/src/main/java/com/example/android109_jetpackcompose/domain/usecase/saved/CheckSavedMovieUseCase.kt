package com.example.android109_jetpackcompose.domain.usecase.saved

import com.example.android109_jetpackcompose.domain.repository.SavedRepository

class CheckSavedMovieUseCase(
    private val repository: SavedRepository
) {
    operator fun invoke(
        movieId: Int,
        onResult: (Boolean) -> Unit
    ) {
        repository.isMovieSaved(movieId, onResult)
    }
}