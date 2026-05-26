package com.example.module6task1.data.mapper


import com.example.module6task1.data.model.PhotoDto
import com.example.module6task1.domain.model.Photo

fun PhotoDto.toDomain(): Photo {
    return Photo(
        id = this.id,
        author = this.author,
        width = this.width,
        height = this.height,
        downloadUrl = this.download_url // Маппинг поля с нижним подчеркиванием в camelCase
    )
}