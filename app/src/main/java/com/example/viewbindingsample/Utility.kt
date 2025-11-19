package com.example.viewbindingsample

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun saveToPrefs(context: Context, users: List<User>){
    val prefs = context.getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    val editor = prefs.edit()

    val gson = Gson()
    val json = gson.toJson(users)

    editor.putString("users_key", json)
    editor.apply()
}


fun loadFromPrefs(context: Context) : MutableList<User>{
    val prefs = context.getSharedPreferences("my_prefs", Context.MODE_PRIVATE)
    val gson = Gson()

    val json = prefs.getString("users_key", null)
    val type = object: TypeToken<MutableList<User>>() {}.type

    val list: MutableList<User> = gson.fromJson(json,type)

    return list
}