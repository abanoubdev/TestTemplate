package com.testtemplate.data.datasource.network

import com.testtemplate.data.model.Post
import retrofit2.http.GET
import retrofit2.http.Headers

interface PostApi {

    @Headers("Content-Type: application/json")
    @GET("/posts")
    suspend fun getPosts(): List<Post>?
}