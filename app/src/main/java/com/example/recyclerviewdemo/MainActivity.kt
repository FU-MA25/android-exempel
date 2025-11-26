package com.example.recyclerviewdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), RecyclerFragment.RecyclerFragListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)


        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fc_main, RecyclerFragment())
            commit()
        }
    }

    override fun addButtonClick() {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fc_main, EditFragment.newInstance(-1))
            addToBackStack(null)
            commit()
        }
    }

    override fun itemClick(id: Int) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fc_main, EditFragment.newInstance(id))
            addToBackStack(null)
            commit()
        }
    }
}