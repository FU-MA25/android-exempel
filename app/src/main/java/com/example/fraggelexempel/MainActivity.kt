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

class MainActivity : AppCompatActivity(), FirstFragment.FirstFragmentListener {

    private lateinit var viewPager: ViewPager2
    private lateinit var tabBar: TabLayout


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewPager = findViewById(R.id.vp_pager)
        tabBar = findViewById(R.id.tab_navigation)


        val adapter = MyPagerAdapter(this)

        viewPager.adapter = adapter
        viewPager.offscreenPageLimit = adapter.itemCount


        TabLayoutMediator(tabBar,viewPager){ tab, position ->
            tab.text = when(position){
                0 -> "första"
                1 -> "andra"
                2 -> "tredje"
                else -> ""
            }

        }.attach()


    }

    override fun FirstFragmentButtonPressed(message: String) {

        val frag3 = supportFragmentManager.findFragmentByTag("f2") as ThirdFragment?

        frag3?.updateMessage(message)

    }


}