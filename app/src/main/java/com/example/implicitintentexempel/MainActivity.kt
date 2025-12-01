package com.example.implicitintentexempel

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.implicitintentexempel.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    val mapFragment = MapsFragment()
    val intentFragment = IntentFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        supportFragmentManager.beginTransaction().apply {
            replace(binding.fcMain.id,mapFragment)
            commit()
        }

       binding.btnIntent.setOnClickListener {
           supportFragmentManager.beginTransaction().apply {
               replace(binding.fcMain.id,intentFragment)
               commit()
           }
       }

        binding.btnMaps.setOnClickListener {
            supportFragmentManager.beginTransaction().apply {
                replace(binding.fcMain.id,mapFragment)
                commit()
            }
        }

    }
}