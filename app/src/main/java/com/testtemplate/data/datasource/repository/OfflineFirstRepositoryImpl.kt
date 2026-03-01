package com.testtemplate.data.datasource.repository

import com.testtemplate.data.datasource.local.PostDao
import com.testtemplate.data.datasource.network.PostApi
import com.testtemplate.data.model.Post
import com.testtemplate.di.IoDispatcher
import jakarta.inject.Inject
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope

//class OfflineFirstRepositoryImpl @Inject constructor(
//    val dao: PostDao,
//    val apiService: PostApi,
//    @param:IoDispatcher val io: CoroutineDispatcher
//) : Repository {
//
//    override suspend fun getPosts(): Flow<List<Post>> = flow {
//        supervisorScope {
//            launch(io) {
//                val remotePosts = apiService.getPosts()
//                dao.insertPosts(remotePosts)
//            }
//            emitAll(dao.getAll().distinctUntilChanged())
//        }
//    }
//}