package com.example.android109_jetpackcompose.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.data.repository.SavedRepositoryImpl
import com.example.android109_jetpackcompose.domain.repository.SavedRepository
import com.example.android109_jetpackcompose.domain.usecase.saved.CheckSavedMovieUseCase
import com.example.android109_jetpackcompose.domain.usecase.saved.GetSavedMovieUseCase
import com.example.android109_jetpackcompose.domain.usecase.saved.RemoveMovieUseCase
import com.example.android109_jetpackcompose.domain.usecase.saved.SaveMovieUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SavedViewModel : ViewModel() {
    private val repository = SavedRepositoryImpl()
    private val saveMovieUseCase = SaveMovieUseCase(repository)
    private val removeMovieUseCase = RemoveMovieUseCase(repository)
    private val checkSavedMovieUseCase = CheckSavedMovieUseCase(repository)
    private val getSavedMoviesUseCase = GetSavedMovieUseCase(repository)

    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved

    private val _savedMovies = MutableStateFlow<List<MovieDetailsModel>>(emptyList())
    val savedMovies: StateFlow<List<MovieDetailsModel>> = _savedMovies

    fun loadSavedMovies() {
        getSavedMoviesUseCase(
            onSuccess = { movies ->
                _savedMovies.value = movies
            },
            onError = { error ->
                Log.e("SavedViewModel", error)
            }
        )
    }

    fun checkMovie(movieId: Int) {
        checkSavedMovieUseCase(movieId) { isSaved ->
            _isSaved.value = isSaved
        }
    }

    fun toggle(movie: MovieDetailsModel) {
        if (_isSaved.value) {
            removeMovieUseCase(
                movie.id,
                onSuccess = {
                    _isSaved.value = false
                    loadSavedMovies()
                    Log.d("SavedViewModel", "Movie removed")
                },
                onError = {
                    Log.e("SavedViewModel", it)
                }
            )
        } else {
            saveMovieUseCase(
                movie,
                onSuccess = {
                    _isSaved.value = true
                    loadSavedMovies()
                    Log.d("SavedViewModel", "Movie saved")
                },
                onError = {
                    Log.e("SavedViewModel", it)
                }
            )
        }
    }
}