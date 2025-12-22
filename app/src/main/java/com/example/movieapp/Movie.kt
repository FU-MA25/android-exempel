package com.example.movieapp

import com.google.gson.annotations.SerializedName

data class Movie (val id:Int,
                  val title:String,
                  @SerializedName("overview")val description: String,
                  @SerializedName("poster_path")val posterPath: String  )
