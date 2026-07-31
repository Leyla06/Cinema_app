package com.example.android109_jetpackcompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android109_jetpackcompose.data.model.GenreModel
import com.example.android109_jetpackcompose.data.model.MovieModel
import com.example.android109_jetpackcompose.data.remote.api.MovieApi
import com.example.android109_jetpackcompose.data.repository.MovieRepositoryImpl
import com.example.android109_jetpackcompose.domain.repository.MovieRepository
import com.example.android109_jetpackcompose.domain.usecase.movie.GetGenresUseCase
import com.example.android109_jetpackcompose.domain.usecase.movie.GetPopularMovieUseCase
import com.example.android109_jetpackcompose.domain.usecase.movie.GetSearchUseCase
import com.example.android109_jetpackcompose.domain.usecase.movie.GetTrendingMovieUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
    private val repository = MovieRepositoryImpl()
    private val getTrendingMoviesUseCase = GetTrendingMovieUseCase(repository)
    private val getPopularMoviesUseCase = GetPopularMovieUseCase(repository)
    private val getGenresUseCase = GetGenresUseCase(repository)
    private val searchMoviesUseCase = GetSearchUseCase(repository)
    private val _trendingMovies = MutableStateFlow<List<MovieModel>>(emptyList())
    val trendingMovies: StateFlow<List<MovieModel>> = _trendingMovies
    private val _recommendedMovies = MutableStateFlow<MovieModel?>(null)
    val recommendedMovies: StateFlow<MovieModel?> = _recommendedMovies
    private val _genres = MutableStateFlow<List<GenreModel>>(emptyList())
    val genres: StateFlow<List<GenreModel>> = _genres
    private val _popularMovies = MutableStateFlow<List<MovieModel>>(emptyList())
    val popularMovies: StateFlow<List<MovieModel>> = _popularMovies
    private val _searchResults = MutableStateFlow<List<MovieModel>>(emptyList())
    val searchResults: StateFlow<List<MovieModel>> = _searchResults

    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText

    init {
        getGenres()
        getTrendingMovies()
        getPopularMovies()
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
                val movies = getTrendingMoviesUseCase().results
                _trendingMovies.value = movies
                _searchResults.value = movies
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
                _genres.value =
                    getGenresUseCase().genres
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun getGenreNames(genreIds: List<Int>): List<String> {
        return genreIds.mapNotNull { id ->
            _genres.value.find { it.id == id }?.name
        }
    }
    fun searchMovies(query: String) {
        _searchText.value = query
        if (query.isBlank()) {
            _searchResults.value = _trendingMovies.value
            return
        }
        viewModelScope.launch {
            try {
                _searchResults.value =
                    searchMoviesUseCase(query)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}