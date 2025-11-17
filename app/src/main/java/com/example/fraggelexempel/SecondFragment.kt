package com.example.fraggelexempel

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView


class SecondFragment : Fragment(R.layout.fragment_second) {




    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val texView = view.findViewById<TextView>(R.id.tv_message)
        val message = arguments?.getString(ARG_MESSAGE) ?: "no message sent"


        texView.text = message

    }


    companion object {

        private const val ARG_MESSAGE = "arg_message"
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment SecondFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(message: String) =
            SecondFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_MESSAGE, message)

                }
            }
    }
}