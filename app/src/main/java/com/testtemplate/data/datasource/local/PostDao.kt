package com.testtemplate.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.testtemplate.data.model.Post
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {

    @Query("SELECT * FROM post")
    fun getAll(): Flow<List<Post>>

    @Insert(onConflict = REPLACE)
    suspend fun insertPosts(posts: List<Post>)
}