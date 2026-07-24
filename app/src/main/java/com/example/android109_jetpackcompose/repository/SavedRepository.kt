package com.example.android109_jetpackcompose.repository

import android.util.Log
import com.example.android109_jetpackcompose.model.MovieDetailsModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SavedRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun saveMovie(
        movie: MovieDetailsModel,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        Log.d("AUTH", "User = ${auth.currentUser?.uid}")
        val uid = auth.currentUser?.uid ?: run {
            Log.d("AUTH", "User is NULL")
            return
        }
        firestore
            .collection("users")
            .document(uid)
            .collection("saved")
            .document(movie.id.toString())
            .set(movie)
            .addOnSuccessListener {
                onSuccess()
                Log.d("AUTH", "Saved successfully")}
            .addOnFailureListener {
                Log.e("AUTH", it.message ?: "")
                onError(it.localizedMessage ?: "Error") }
    }

    fun removeMovie(
        movieId: Int,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val uid = auth.currentUser?.uid ?: return
        firestore
            .collection("users")
            .document(uid)
            .collection("saved")
            .document(movieId.toString())
            .delete()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.localizedMessage ?: "Error") }
    }

    fun isMovieSaved(
        movieId: Int,
        onResult: (Boolean) -> Unit
    ) {
        val uid = auth.currentUser?.uid ?: return
        firestore
            .collection("users")
            .document(uid)
            .collection("saved")
            .document(movieId.toString())
            .get()
            .addOnSuccessListener { onResult(it.exists()) }
    }

    fun getSavedMovies(
        onSuccess: (List<MovieDetailsModel>) -> Unit,
        onError: (String) -> Unit
    ) {
        val uid = auth.currentUser?.uid ?: return
        firestore
            .collection("users")
            .document(uid)
            .collection("saved")
            .get()
            .addOnSuccessListener { result ->
                val movies = result.toObjects(MovieDetailsModel::class.java)
                onSuccess(movies)
            }
            .addOnFailureListener { onError(it.localizedMessage ?: "Error") }
    }
}