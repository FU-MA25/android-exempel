package com.example.fraggelexempel

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText


class FirstFragment : Fragment(R.layout.fragment_first){

    interface FirstFragmentListener{
        fun FirstFragmentButtonPressed(message: String)
    }

    var owner: FirstFragmentListener? = null

    lateinit var inputField: EditText

    override fun onAttach(context: Context) {
        super.onAttach(context)

        try{
            owner = context as FirstFragmentListener
            Log.i("SOUT","Listener implemented in owner Activity")
        } catch (e: Exception){
            Log.e("SOUT","Listener NOT implemented in owner Activity")
        }

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        inputField = view.findViewById(R.id.et_input)
        val button = view.findViewById<Button>(R.id.btn_send)

        button.setOnClickListener {
            val message = inputField.text.toString()
            owner?.FirstFragmentButtonPressed(message)
        }

    }


    override fun onDetach() {
        super.onDetach()

        owner = null
    }


}