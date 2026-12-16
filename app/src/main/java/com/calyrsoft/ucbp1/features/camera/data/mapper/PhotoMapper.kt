package com.calyrsoft.ucbp1.features.camera.data.mapper

import com.calyrsoft.ucbp1.features.camera.data.database.entity.PhotoEntity
import com.calyrsoft.ucbp1.features.camera.domain.model.Photo

fun PhotoEntity.toDomain(): Photo {
    return Photo(
        id = id,
        uri = uri,
        fileName = fileName,
        capturedDate = capturedDate,
        downloadedPath = downloadedPath,
        downloadedDate = downloadedDate
    )
}

fun Photo.toEntity(): PhotoEntity {
    return PhotoEntity(
        id = id,
        uri = uri,
        fileName = fileName,
        capturedDate = capturedDate,
        downloadedPath = downloadedPath,
        downloadedDate = downloadedDate
    )
}

