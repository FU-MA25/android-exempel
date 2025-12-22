package com.example.movieapp

import android.util.Log
import com.example.movieapp.BuildConfig

class MovieRepository {





    private val api = RetrofitClient.api

    //api nyckel lagrasa i local.properties och hämtas i build.gradle via BulidConfig
    private val apiKey = "Bearer ${BuildConfig.TMDB_ACCESS_TOKEN}"

    //fullösning: api nyckel lagras i en Secrets.kt fil som läggs till gitignore. OBS! gör inte detta i produktion!
    private val apKey2 = "Bearer ${API_KEY}"

    suspend fun searchMovies(query: String) : List<Movie>{
        Log.i("SOUT",apiKey)
        return api.searchMovies(query, apiKey).results
    }

}