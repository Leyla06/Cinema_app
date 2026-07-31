package com.example.android109_jetpackcompose.domain.repository

import android.util.Log
import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

interface SavedRepository {
    fun saveMovie(
        movie: MovieDetailsModel,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )
    fun removeMovie(
        movieId: Int,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    )
    fun isMovieSaved(
        movieId: Int,
        onResult: (Boolean) -> Unit
    )
    fun getSavedMovies(
        onSuccess: (List<MovieDetailsModel>) -> Unit,
        onError: (String) -> Unit
    )
}