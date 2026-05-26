package com.example.module6task1.domain.usecase


import com.example.module6task1.domain.model.Photo
import com.example.module6task1.domain.repository.PhotoRepository

class GetPhotosUseCase(private val repository: PhotoRepository) {
    // Оператор invoke позволяет вызывать класс как функцию: getPhotosUseCase()
    suspend operator fun invoke(): List<Photo> {
        return repository.getPhotos()
    }
}