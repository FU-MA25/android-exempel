package com.example.fraggelexempel

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var bottomPager: ViewPager2

    private lateinit var tabBar: TabLayout
    private lateinit var tabBottom: TabLayout

    private lateinit var inputField: EditText


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewPager = findViewById(R.id.vp_pager)
        bottomPager = findViewById(R.id.vp_pager_bottom)
        tabBar = findViewById(R.id.tab_navigation)
        tabBottom = findViewById(R.id.bottom_navigation)
        inputField = findViewById(R.id.et_input)
        val sendButton = findViewById<Button>(R.id.btn_send)

        val adapter = MyPagerAdapter(this)
        val bottomAdapter = MyPagerAdapter(this)

        viewPager.adapter = adapter
        bottomPager.adapter = bottomAdapter

        viewPager.offscreenPageLimit = adapter.itemCount
        bottomPager.offscreenPageLimit = bottomAdapter.itemCount



        TabLayoutMediator(tabBar,viewPager){ tab, position ->
            tab.text = when(position){
                0 -> "första"
                1 -> "andra"
                2 -> "tredje"
                else -> ""
            }

        }.attach()

        TabLayoutMediator(tabBottom,bottomPager){ tab, position ->
            tab.text = when(position){
                0 -> "första"
                1 -> "andra"
                2 -> "tredje"
                else -> ""
            }

        }.attach()


        sendButton.setOnClickListener {
            val  message= inputField.text.toString()

            adapter.thirdFragment.updateMessage(message)
            bottomAdapter.thirdFragment.updateMessage(message.reversed())
        }

    }
}