package com.example.roomdemo

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [TodoItem::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun todoDao(): TodoDAO

    companion object {

        private var _instance: AppDatabase? = null

        fun getInstance(): AppDatabase {

            return _instance ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    App.context,
                    AppDatabase::class.java,
                    "my_database"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()

                _instance = instance
                instance

            }
        }

    }


}