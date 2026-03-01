package com.testtemplate.data.datasource.network

sealed interface ApiResponse<out T> {
    data class Success<T>(val data: T) : ApiResponse<T>
    data class Error(val throwable: Throwable) : ApiResponse<Nothing>
    data object Empty : ApiResponse<Nothing>
}