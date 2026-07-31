package com.example.android109_jetpackcompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.data.repository.MovieRepositoryImpl
import com.example.android109_jetpackcompose.domain.repository.MovieRepository
import com.example.android109_jetpackcompose.domain.usecase.movie.GetMovieDetailsUseCase
import com.example.android109_jetpackcompose.domain.usecase.movie.GetTrailerUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieDetailsViewModel: ViewModel() {
    private val repository = MovieRepositoryImpl()
    private val getMovieDetailsUseCase =
        GetMovieDetailsUseCase(repository)
    private val getTrailerUseCase =
        GetTrailerUseCase(repository)
    private val _movie = MutableStateFlow<MovieDetailsModel?>(null)
    val movie: StateFlow<MovieDetailsModel?> = _movie
    private val _trailerKey = MutableStateFlow("")
    val trailerKey: StateFlow<String> = _trailerKey
    fun getMovie(movieId: Int) {
        viewModelScope.launch {
            try {
                _movie.value = getMovieDetailsUseCase(movieId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun getTrailer(movieId: Int) {
        viewModelScope.launch {
            try {
                _trailerKey.value = getTrailerUseCase(movieId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}