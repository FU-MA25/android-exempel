package com.example.fragmentmanagerexempel

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fragmentmanagerexempel.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), LoginFragment.LoginFragmentListener, HomeFragment.HomeFragmentListener {

    lateinit var binding: ActivityMainBinding

    var loginFragment = LoginFragment()
    var homeFragment = HomeFragment()

    val userList = listOf(User("Bill","pass123"),
        User("admin","admin123"))


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val transaction = supportFragmentManager.beginTransaction()
        transaction.add(binding.fcMain.id, loginFragment,"login")
        transaction.commit()

        Log.i("SOUT","taggen är:${loginFragment.tag}")



    }

    override fun loginButtonClicked(username: String, password: String) {


        val user = userList.find { it.name.equals(username, ignoreCase = true) }

        if(user == null){
            Toast.makeText(this,"användaren med namn $username kunde inte hittas...", Toast.LENGTH_SHORT).show()
            return
        }

        if(password == user.password){
            supportFragmentManager.beginTransaction().apply {
                val bundle = Bundle()
                bundle.putString("message_key", "välkommen $username!!!")
                homeFragment.arguments = bundle
                replace(binding.fcMain.id, homeFragment, "home")
                commit()

            }
        } else{
            Toast.makeText(this,"fel lösenord", Toast.LENGTH_SHORT).show()
            return
        }



    }

    override fun LogoutButtonClicked() {
        supportFragmentManager.beginTransaction().replace(binding.fcMain.id,loginFragment).commit()
    }
}