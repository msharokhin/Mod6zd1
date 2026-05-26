package com.example.module6task1.presentation.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.module6task1.domain.model.Photo
import com.example.module6task1.domain.repository.PhotoRepository
import kotlinx.coroutines.launch

sealed class PhotoState {
    object Loading : PhotoState()
    data class Success(val photos: List<Photo>) : PhotoState()
    data class Error(val message: String) : PhotoState()
}

class PhotoViewModel(private val repository: PhotoRepository) : ViewModel() {
    var state by mutableStateOf<PhotoState>(PhotoState.Loading)
        private set

    init { loadPhotos() }

    fun loadPhotos() {
        viewModelScope.launch {

            state = PhotoState.Loading

            try {
                val photos = repository.getPhotos()
                state = PhotoState.Success(photos)
            } catch (e: Exception) {
                state = PhotoState.Error(e.localizedMessage ?: "Unknown Error")

            }
        }
    }
}