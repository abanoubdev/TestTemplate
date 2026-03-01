package com.testtemplate.data.datasource.repository

import com.testtemplate.data.datasource.network.ApiResponse
import com.testtemplate.data.model.Post
import kotlinx.coroutines.flow.Flow

interface Repository {
    fun getPosts(): Flow<ApiResponse<List<Post>>>
}