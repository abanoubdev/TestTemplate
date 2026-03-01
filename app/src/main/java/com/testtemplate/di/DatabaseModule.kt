package com.testtemplate.di

import android.content.Context
import androidx.room.Room
import com.testtemplate.data.datasource.local.AppDatabase
import com.testtemplate.data.datasource.local.PostDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
internal class DatabaseModule {

    @Provides
    @Singleton
    fun providesPostDao(
        @ApplicationContext context: Context
    ): PostDao {
        val db = Room.databaseBuilder(context, AppDatabase::class.java, "posts-database").build()
        return db.postDao()
    }
}