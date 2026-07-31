package com.example.android109_jetpackcompose.domain.usecase.saved

import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.domain.repository.SavedRepository

class GetSavedMovieUseCase(
    private val repository: SavedRepository
) {
    operator fun invoke(
        onSuccess: (List<MovieDetailsModel>) -> Unit,
        onError: (String) -> Unit
    ) {
        repository.getSavedMovies(onSuccess, onError)
    }
}