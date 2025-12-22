package com.example.movieapp

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface TMDBApi {

    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query")query: String,
        @Header("Authorization") apiKey:String
    ): SearchResponse


}