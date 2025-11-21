package com.example.fragmentmanagerexempel

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.fragmentmanagerexempel.databinding.FragmentLoginBinding


class LoginFragment : Fragment() {

    interface LoginFragmentListener {
        fun loginButtonClicked(username: String, password: String)
    }

    lateinit var binding: FragmentLoginBinding

    var ownerActivity: LoginFragmentListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)


        try {
            ownerActivity = context as LoginFragmentListener
            Log.i("SOUT", "Login Fragment listener implemented successfully")

        } catch (e: Exception){
            Log.e("SOUT", "FAILED! Login Fragment listener NOT implemented...")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentLoginBinding.inflate(inflater, container, false)

        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener {
            val name = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()

            binding.etUsername.text.clear()
            binding.etPassword.text.clear()

            ownerActivity?.loginButtonClicked(name,password)
        }
    }

    override fun onDetach() {
        super.onDetach()
        ownerActivity = null
    }


}