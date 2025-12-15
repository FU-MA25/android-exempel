package com.example.roomdemo

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

class TodoRepository {
    private val todoDao = AppDatabase.getInstance().todoDao()

    val items: Flow<List<TodoItem>> = todoDao.getAllTodos()


    fun addTodo(item: TodoItem){
        todoDao.addTodo(item)
    }



    fun updateTodo(item: TodoItem){
        todoDao.updateTodo(item)
    }


    fun deleteTodo(item: TodoItem){
        todoDao.deleteTodo(item)
    }


}