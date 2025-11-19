package com.example.viewbindingsample

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.viewbindingsample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    lateinit var adapter: ArrayAdapter<String>
    var userList = mutableListOf<User>()
    var nameList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)


//         userList = mutableListOf(User("Bill",44),
//             User("Banarne", 67),
//             User("Bosse",23)
//         )

        userList = loadFromPrefs(this)

        for(user in userList){
            nameList.add("name: ${user.name}, age: ${user.age}")
        }



        setContentView(binding.root)

        adapter = ArrayAdapter<String>(this,android.R.layout.simple_list_item_1, nameList)
        adapter.notifyDataSetChanged()

        binding.lvUsers.adapter = adapter

        binding.btnAdd.setOnClickListener {


            val name = binding.etName.text.toString()
            val age = binding.etAge.text.toString().toInt()
            userList.add(User(name,age))

            val string = "name: ${name}, age: ${age}"

            nameList.add(string)
            adapter.notifyDataSetChanged()

            saveToPrefs(this,userList)
        }

        binding.btnRemove.setOnClickListener {

        }
    }
}