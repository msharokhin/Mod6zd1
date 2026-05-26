package com.example.module6task1.data.remote

import com.example.module6task1.data.model.PhotoDto
import retrofit2.http.GET

interface PicsumApi {
    @GET("v2/list")
    suspend fun getPhotos(): List<PhotoDto>
}