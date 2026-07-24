package com.example.android109_jetpackcompose.api

import com.example.android109_jetpackcompose.model.GenreResponse
import com.example.android109_jetpackcompose.model.MovieDetailsModel
import com.example.android109_jetpackcompose.model.MovieResponse
import com.example.android109_jetpackcompose.model.VideoResponse
import com.example.android109_jetpackcompose.model.auth.AccountResponse
import com.example.android109_jetpackcompose.model.auth.RequestTokenResponse
import com.example.android109_jetpackcompose.model.auth.SessionRequest
import com.example.android109_jetpackcompose.model.auth.SessionResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApi {
    @GET("trending/movie/day")
    suspend fun getTrendingMovies(): MovieResponse
    @GET("movie/popular")
    suspend fun getPopularMovies(): MovieResponse
    @GET("genre/movie/list")
    suspend fun getMovieGenres(): GenreResponse
    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int
    ): MovieDetailsModel
    @GET("authentication/token/new")
    suspend fun createRequestToken(): RequestTokenResponse
    @POST("authentication/session/new")
    suspend fun createSession(
        @Body body: SessionRequest
    ): SessionResponse
    @GET("account")
    suspend fun getAccountDetails(
        @Query("session_id") sessionId: String
    ): AccountResponse
    @GET("movie/{movie_id}/videos")
    suspend fun getMovieVideos(
        @Path("movie_id") movieId: Int
    ): VideoResponse
}