package com.example.android109_jetpackcompose.data.remote.api

import com.example.android109_jetpackcompose.data.remote.dto.GenreResponse
import com.example.android109_jetpackcompose.data.model.MovieDetailsModel
import com.example.android109_jetpackcompose.data.remote.dto.MovieResponse
import com.example.android109_jetpackcompose.data.remote.dto.VideoResponse
import retrofit2.http.GET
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
    @GET("movie/{movie_id}/videos")
    suspend fun getMovieVideos(
        @Path("movie_id") movieId: Int
    ): VideoResponse
    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query") query: String
    ): MovieResponse
}