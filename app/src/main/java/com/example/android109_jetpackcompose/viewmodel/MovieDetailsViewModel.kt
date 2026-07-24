package com.example.android109_jetpackcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android109_jetpackcompose.model.MovieDetailsModel
import com.example.android109_jetpackcompose.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieDetailsViewModel: ViewModel() {
    private val repository = MovieRepository()
    private val _movie = MutableStateFlow<MovieDetailsModel?>(null)
    val movie: StateFlow<MovieDetailsModel?> = _movie
    private val _trailerKey = MutableStateFlow("")
    val trailerKey: StateFlow<String> = _trailerKey
    fun getMovie(movieId: Int) {
        viewModelScope.launch {
            try {
                _movie.value = repository.getMovieDetails(movieId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun getTrailer(movieId: Int) {
        viewModelScope.launch {
            try {
                val response = repository.getMovieVideos(movieId)

                val trailer = response.results.firstOrNull {
                    it.site == "YouTube" && it.type == "Trailer"
                }
                _trailerKey.value = trailer?.key ?: ""
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}