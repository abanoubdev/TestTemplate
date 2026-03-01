package com.testtemplate.presentation.postList

import com.testtemplate.data.model.Post

sealed interface PostListUiState {
    data object Loading : PostListUiState
    data object Empty : PostListUiState
    data class Success(val posts: List<Post>) : PostListUiState
    data class Error(val throwable: Throwable) : PostListUiState
}