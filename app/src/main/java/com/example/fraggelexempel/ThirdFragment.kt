package com.example.fraggelexempel

import android.os.Bundle
import android.os.Message
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView


class ThirdFragment : Fragment() {

    private var messageView: TextView? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_third, container, false)
        messageView = view.findViewById<TextView>(R.id.tv_message)

        return view
    }

    fun updateMessage(message: String){
        messageView?.text = message
    }


}