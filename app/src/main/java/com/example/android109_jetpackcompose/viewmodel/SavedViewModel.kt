package com.example.android109_jetpackcompose.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.android109_jetpackcompose.model.MovieDetailsModel
import com.example.android109_jetpackcompose.repository.SavedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SavedViewModel : ViewModel() {
    private val repository = SavedRepository()
    
    private val _isSaved = MutableStateFlow(false)
    val isSaved: StateFlow<Boolean> = _isSaved

    private val _savedMovies = MutableStateFlow<List<MovieDetailsModel>>(emptyList())
    val savedMovies: StateFlow<List<MovieDetailsModel>> = _savedMovies

    fun loadSavedMovies() {
        repository.getSavedMovies(
            onSuccess = { movies ->
                _savedMovies.value = movies
            },
            onError = { error ->
            }
        )
    }

    fun checkMovie(movieId: Int) {
        repository.isMovieSaved(movieId) {
            _isSaved.value = it
        }
    }

    fun toggle(movie: MovieDetailsModel) {
        Log.e("MyTag", "Clicked")
        if (_isSaved.value) {
            repository.removeMovie(
                movie.id,
                onSuccess = {
                    _isSaved.value = false
                    Log.e("MyTag", "Removed") },
                onError = {}
            )
        } else {
            repository.saveMovie(
                movie,
                onSuccess = {
                    _isSaved.value = true
                    Log.e("MyTag", "Saved")},
                onError = {}
            )
        }
    }
}