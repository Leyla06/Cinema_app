package com.example.android109_jetpackcompose.domain.usecase.saved

import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.domain.repository.SavedRepository

class SaveMovieUseCase(
    private val repository: SavedRepository
) {
    operator fun invoke(
        movie: MovieDetailsModel,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        repository.saveMovie(movie, onSuccess, onError)
    }
}