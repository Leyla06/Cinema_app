package com.example.android109_jetpackcompose.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android109_jetpackcompose.model.GenreModel
import com.example.android109_jetpackcompose.model.MovieModel
import com.example.android109_jetpackcompose.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
    private val repository = MovieRepository()
    private val _trendingMovies = MutableStateFlow<List<MovieModel>>(emptyList())
    val trendingMovies: StateFlow<List<MovieModel>> = _trendingMovies
    private val _recommendedMovies = MutableStateFlow<MovieModel?>(null)
    val recommendedMovies: StateFlow<MovieModel?> = _recommendedMovies
    private val _genres = MutableStateFlow<List<GenreModel>>(emptyList())
    val genres: StateFlow<List<GenreModel>> = _genres
    private val _popularMovies = MutableStateFlow<List<MovieModel>>(emptyList())
    val popularMovies: StateFlow<List<MovieModel>> = _popularMovies

    init {
        getGenres()
        getTrendingMovies()
    }
    private fun getPopularMovies() {
        viewModelScope.launch {
            try {
                _popularMovies.value = repository.getPopularMovies().results
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    private fun getTrendingMovies() {
        viewModelScope.launch {
            try {
                val movies = repository.getTrendingMovies().results
                _trendingMovies.value = movies
                if (movies.isNotEmpty()) {
                    _recommendedMovies.value = movies.first()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    private fun getGenres() {
        viewModelScope.launch {
            try {
                _genres.value = repository.getMovieGenres().genres
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun getGenreNames(genreIds: List<Int>): List<String> {
        return genreIds.mapNotNull { id->
            genres.value.find { it.id == id }?.name
        }
    }
}