package com.example.android109_jetpackcompose.data.repository

import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.domain.repository.SavedRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SavedRepositoryImpl: SavedRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    override fun saveMovie(
        movie: MovieDetailsModel,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            onError("User not logged in")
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
            }
            .addOnFailureListener {
                onError(it.localizedMessage ?: "Unknown error")
            }
    }

    override fun removeMovie(
        movieId: Int,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            onError("User not logged in")
            return
        }
        firestore
            .collection("users")
            .document(uid)
            .collection("saved")
            .document(movieId.toString())
            .delete()
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onError(it.localizedMessage ?: "Unknown error")
            }
    }

    override fun isMovieSaved(movieId: Int, onResult: (Boolean) -> Unit) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            onResult(false)
            return
        }
        firestore
            .collection("users")
            .document(uid)
            .collection("saved")
            .document(movieId.toString())
            .get()
            .addOnSuccessListener {
                onResult(it.exists())
            }
            .addOnFailureListener {
                onResult(false)
            }
    }

    override fun getSavedMovies(
        onSuccess: (List<MovieDetailsModel>) -> Unit,
        onError: (String) -> Unit
    ) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            onError("User not logged in")
            return
        }
        firestore
            .collection("users")
            .document(uid)
            .collection("saved")
            .get()
            .addOnSuccessListener { result ->
                val movies =
                    result.toObjects(MovieDetailsModel::class.java)

                onSuccess(movies)
            }
            .addOnFailureListener {
                onError(it.localizedMessage ?: "Unknown error")
            }
    }
}