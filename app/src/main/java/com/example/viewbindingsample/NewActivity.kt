package com.example.viewbindingsample

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.viewbindingsample.databinding.ActivityNewBinding

class NewActivity : AppCompatActivity() {

    lateinit var binding: ActivityNewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       binding = ActivityNewBinding.inflate(layoutInflater)


        setContentView(binding.root)

    }
}