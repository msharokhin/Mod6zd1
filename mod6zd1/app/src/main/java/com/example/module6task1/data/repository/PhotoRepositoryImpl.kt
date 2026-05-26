package com.example.module6task1.data.repository

import com.example.module6task1.data.mapper.toDomain
import com.example.module6task1.data.remote.PicsumApi
import com.example.module6task1.domain.model.Photo
import com.example.module6task1.domain.repository.PhotoRepository

class PhotoRepositoryImpl(private val api: PicsumApi) : PhotoRepository {
    override suspend fun getPhotos(): List<Photo> {
        return api.getPhotos().map { it.toDomain() } // Используем расширение из PhotoMapper.kt
    }
}
