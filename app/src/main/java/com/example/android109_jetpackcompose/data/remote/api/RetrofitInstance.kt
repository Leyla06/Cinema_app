package com.example.android109_jetpackcompose.data.remote.api

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val BASE_URL = "https://api.themoviedb.org/3/"
    private const val TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI1MjdiYzU3ZThjYTU3YzY4MGUwM2MzYzFkYTE4YWU0ZCIsIm5iZiI6MTc4NDcyMDM3OS4zMzcsInN1YiI6IjZhNjBhYmZiMjczNzc0OTMxM2VhMGFiNSIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.pKCRYCUuhLUeCD8WP7n0Tlt0P1K-68HgAAFCc6xMDs0"
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val authInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer $TOKEN")
            .addHeader("accept", "application/json")
            .build()
        chain.proceed(request)
    }
    private val client = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(logging)
        .build()
    val api: MovieApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(MovieApi::class.java)
}