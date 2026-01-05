package com.example.recyclerviewdemo

import android.content.Intent

import androidx.credentials.CredentialManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.get
import androidx.lifecycle.lifecycleScope
import com.example.recyclerviewdemo.databinding.ActivityLoginBinding
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    lateinit var binding: ActivityLoginBinding

    lateinit var authViewModel: AuthViewModel

    lateinit var credentialManager: CredentialManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        authViewModel = ViewModelProvider(this).get(AuthViewModel::class.java)

        credentialManager = CredentialManager.create(this)

        binding.btnRegister.setOnClickListener {
            if (checkValidInput()){

                register()
            }

        }

        binding.btnLogin.setOnClickListener {
            if(checkValidInput()){

                login()
            }

        }

        binding.btnGoogleLogin.setOnClickListener {
            loginWithGoogle()
        }

    }

    private fun loginWithGoogle() {
        lifecycleScope.launch {
            try {
                val googleIdOption = GetGoogleIdOption.Builder()
                    .setFilterByAuthorizedAccounts(false)
                    .setServerClientId(baseContext.getString(R.string.default_web_client_id))
                    .build()

                val request = GetCredentialRequest.Builder()
                    .addCredentialOption(googleIdOption)
                    .build()


                val result = credentialManager.getCredential(
                    this@LoginActivity,
                    request)

                handleSignIn(result)
            } catch (e: GetCredentialException){
                handleFailure(e)
            }

        }
    }

    private fun handleSignIn(result: GetCredentialResponse) {

        if(result.credential is CustomCredential && result.credential.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL){
            val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(result.credential.data)

            val idToken = googleIdTokenCredential.idToken

            authViewModel.loginWithGoogle(idToken,
                {
                    val user = authViewModel.getCurrentUser()

//                Toast.makeText(this,"inlogg lyckad: ${user?.email}", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
            },{
                Toast.makeText(this,"misslyckaddes: ${it.message}", Toast.LENGTH_SHORT).show()
            })
        }

    }

    private fun handleFailure(e: GetCredentialException){
        when(e){
            is GetCredentialCancellationException -> {
                Toast.makeText(this,"Inloggning avbruten", Toast.LENGTH_SHORT).show()
            }
            is NoCredentialException -> {
                Toast.makeText(this,"Inga google konton på enheten", Toast.LENGTH_SHORT).show()
            }
            else -> {
                Toast.makeText(this,"Error!: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun register(){
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()

        authViewModel.register(email,password){
            if (it.isSuccessful){
                clearFields()
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            } else{
                Toast.makeText(this,it.exception?.message.toString(), Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun login(){
        val email = binding.etEmail.text.toString()
        val password = binding.etPassword.text.toString()

        authViewModel.login(email,password,{
            clearFields()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        },{
            Toast.makeText(this,it.message.toString(), Toast.LENGTH_SHORT).show()
        })
    }

    fun clearFields(){
        binding.etEmail.text.clear()
        binding.etPassword.text.clear()
    }

    fun checkValidInput(): Boolean{
        var check = true

        if(binding.etPassword.text.isBlank()){
            check = false
            Toast.makeText(this,"password cannot be blank", Toast.LENGTH_SHORT).show()
        }
        if (binding.etEmail.text.isBlank()){
            check = false
            Toast.makeText(this,"email cannot be blank", Toast.LENGTH_SHORT).show()
        }
        if(binding.etPassword.text.length < 6){
            check = false
            Toast.makeText(this,"password too short, min 6 characters", Toast.LENGTH_SHORT).show()
        }

        return check
    }
}