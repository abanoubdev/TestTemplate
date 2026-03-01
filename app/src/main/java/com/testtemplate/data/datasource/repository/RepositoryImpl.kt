package com.testtemplate.data.datasource.repository

import com.testtemplate.data.datasource.network.ApiResponse
import com.testtemplate.data.datasource.network.PostApi
import com.testtemplate.data.model.Post
import com.testtemplate.di.IoDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class RepositoryImpl @Inject constructor(
    val apiService: PostApi, @param:IoDispatcher val io: CoroutineDispatcher
) : Repository {

    override fun getPosts(): Flow<ApiResponse<List<Post>>> = flow {
        val remotePosts = apiService.getPosts()
        if (remotePosts == null) {
            emit(ApiResponse.Error(Throwable("Unknown Error")))
        } else if (remotePosts.isEmpty()) {
            emit(ApiResponse.Empty)
        } else {
            emit(ApiResponse.Success(remotePosts))
        }
    }.distinctUntilChanged()
        .flowOn(io)
        .catch {
            emit(ApiResponse.Error(it))
        }
}