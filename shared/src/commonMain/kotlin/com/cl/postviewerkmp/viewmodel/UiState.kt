package com.cl.postviewerkmp.viewmodel

import com.cl.postviewerkmp.data.Post

sealed class UiState {
    object Loading : UiState()
    data class Success(val posts: List<Post>) : UiState()
    data class Error(val message: String) : UiState()
}