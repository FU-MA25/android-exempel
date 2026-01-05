package com.example.recyclerviewdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.recyclerviewdemo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(){

    lateinit var binding: ActivityMainBinding
    lateinit var auth: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = ViewModelProvider(this)[AuthViewModel::class.java]

        binding.tvEmail.text = auth.getCurrentUser()?.email

        supportFragmentManager.beginTransaction().apply {
            replace(binding.fcMain.id, RecyclerFragment())
            commit()
        }

        binding.btnLogout.setOnClickListener {
            auth.signOut()
            finish()
        }
    }


}