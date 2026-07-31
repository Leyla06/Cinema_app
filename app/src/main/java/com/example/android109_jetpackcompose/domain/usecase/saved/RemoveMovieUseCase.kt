package com.example.android109_jetpackcompose.domain.usecase.saved

import com.example.android109_jetpackcompose.domain.repository.SavedRepository

class RemoveMovieUseCase (
    private val repository: SavedRepository
){
    operator fun invoke(
        movieId: Int,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ){
        repository.removeMovie(movieId, onSuccess, onError)
    }
}
