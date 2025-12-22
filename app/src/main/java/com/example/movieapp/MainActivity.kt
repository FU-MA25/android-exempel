package com.example.movieapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.movieapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var vm: MovieViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        vm = ViewModelProvider(this).get(MovieViewModel::class.java)

        vm.movies.observe(this){movies ->

            movies.forEach { movie -> Log.i("SOUT", movie.toString()) }

            if(movies.isNotEmpty()){

                binding.tvTitle.text = movies.first().title
                binding.tvDescription.text = movies.first().description

                movies.first().posterPath.let{ posterPath ->
                    val baseUrl = "https://image.tmdb.org/t/p/w500"+posterPath
                    Glide.with(this).load(baseUrl).into(binding.imgPoster)
                }
            }

        }

        vm.error.observe(this){
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }

        binding.btnSearch.setOnClickListener {
            val query = binding.etQuery.text.toString()
            vm.search(query)
        }




    }
}