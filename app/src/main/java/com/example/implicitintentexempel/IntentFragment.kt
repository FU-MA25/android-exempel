package com.example.implicitintentexempel

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.implicitintentexempel.databinding.FragmentIntentBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [IntentFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class IntentFragment : Fragment() {

    lateinit var binding: FragmentIntentBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentIntentBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnAction.setOnClickListener {
            //callAFriend()
            //surfTheWeb()
            //maps()
            sendStuff()
        }

    }

    fun callAFriend(){
        val telUri = Uri.parse("tel:0701234567")
        val callIntent = Intent(Intent.ACTION_DIAL,telUri)
        startActivity(callIntent)
    }

    fun surfTheWeb(){
        val webUri = Uri.parse("https://www.android.com")
        val webIntent = Intent(Intent.ACTION_VIEW, webUri)
        startActivity(webIntent)

    }

    fun maps(){
        val mapUri = Uri.parse("geo:59.0,18.0?z=20&q=restaurants")
        val mapIntent = Intent(Intent.ACTION_VIEW,mapUri)
        startActivity(mapIntent)
    }

    fun sendStuff(){
        val sendIntent = Intent(Intent.ACTION_SEND)
        sendIntent.putExtra(Intent.EXTRA_TEXT, "hej från min app")
        sendIntent.type ="text/plain"
        startActivity(sendIntent)
    }




}