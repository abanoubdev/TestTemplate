@file:OptIn(ExperimentalCoroutinesApi::class)

package com.testtemplate.presentation.postList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.testtemplate.data.datasource.network.ApiResponse
import com.testtemplate.data.datasource.repository.Repository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PostListViewModel @Inject constructor(val repository: Repository) : ViewModel() {

    private val refreshTrigger = MutableSharedFlow<Unit>(replay = 1).apply {
        tryEmit(Unit)
    }

    val _isRefreshing = MutableStateFlow(false)

    val isRefreshing = _isRefreshing.asStateFlow()

    val uiState: StateFlow<PostListUiState> = refreshTrigger
        .flatMapLatest {
            repository.getPosts()
                .onStart {
                    _isRefreshing.value = true
                }.distinctUntilChanged()
                .onCompletion {
                    _isRefreshing.value = false
                }.map { apiResponse ->
                    when (apiResponse) {
                        is ApiResponse.Empty -> PostListUiState.Empty
                        is ApiResponse.Error -> PostListUiState.Error(apiResponse.throwable)
                        is ApiResponse.Success -> PostListUiState.Success(apiResponse.data)
                    }
                }.catch {
                    PostListUiState.Error(it)
                }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PostListUiState.Loading
        )

    fun retry() {
        refreshTrigger.tryEmit(Unit)
    }
}