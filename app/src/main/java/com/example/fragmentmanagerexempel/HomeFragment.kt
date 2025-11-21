package com.example.fragmentmanagerexempel

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.fragmentmanagerexempel.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {

    interface HomeFragmentListener{
        fun LogoutButtonClicked()
    }

    var ownerActivity: HomeFragmentListener? = null

    lateinit var binding: FragmentHomeBinding


    override fun onAttach(context: Context) {
        super.onAttach(context)

        try {
            ownerActivity = context as HomeFragmentListener
            Log.i("SOUT", "Home Fragment listener implemented successfully")
        } catch (e: Exception){
            Log.e("SOUT", "FAILED! Home Fragment listener NOT implemented...")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding = FragmentHomeBinding.inflate(inflater,container,false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val message = arguments?.getString("message_key") ?: "tjena främling!"

        binding.textView3.text = message

        binding.btnLogout.setOnClickListener {
            ownerActivity?.LogoutButtonClicked()
        }
    }

    override fun onDetach() {
        super.onDetach()
        ownerActivity = null
    }


}