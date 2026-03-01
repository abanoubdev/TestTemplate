package com.testtemplate.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.testtemplate.data.model.Post

@Database(entities = [Post::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao
}