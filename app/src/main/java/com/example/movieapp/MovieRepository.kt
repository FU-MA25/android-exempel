package com.example.movieapp

import android.util.Log
import com.example.movieapp.BuildConfig

class MovieRepository {





    private val api = RetrofitClient.api
    private val apiKey = "Bearer ${BuildConfig.TMDB_ACCESS_TOKEN}"
    private val apKey2 = "Bearer ${API_KEY}"

    suspend fun searchMovies(query: String) : List<Movie>{
        Log.i("SOUT",apiKey)
        return api.searchMovies(query, apiKey).results
    }

}