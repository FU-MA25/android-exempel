package com.example.fraggelexempel

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class MyPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity){

    val thirdFragment: ThirdFragment = ThirdFragment()

    override fun createFragment(position: Int): Fragment {

       return when(position){
           0 -> FirstFragment()
           1 -> SecondFragment.newInstance("åh vilken fin text!!")
           2 -> thirdFragment
           else -> FirstFragment()
       }
    }

    override fun getItemCount(): Int = 3
}