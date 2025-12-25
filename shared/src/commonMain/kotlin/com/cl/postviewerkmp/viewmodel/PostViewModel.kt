package com.cl.postviewerkmp.viewmodel

import com.cl.postviewerkmp.data.PostRepository
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class PostViewModel(
    private val repository: PostRepository = PostRepository()
) {
    private val viewModelScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    fun loadPosts() {
        _uiState.value = UiState.Loading

        viewModelScope.launch {
            repository.getPosts()
                .onSuccess {
                    _uiState.value = UiState.Success(it.take(20)) // pagination
                }
                .onFailure {
                    _uiState.value = UiState.Error(it.message ?: "Unknown error")
                }
        }
    }
}