package com.calyrsoft.ucbp1.features.camera.data.repository

import com.calyrsoft.ucbp1.features.camera.data.database.dao.PhotoDao
import com.calyrsoft.ucbp1.features.camera.data.mapper.toDomain
import com.calyrsoft.ucbp1.features.camera.data.mapper.toEntity
import com.calyrsoft.ucbp1.features.camera.domain.model.Photo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PhotoRepository(
    private val photoDao: PhotoDao
) {
    fun getAllPhotos(): Flow<List<Photo>> {
        return photoDao.getAllPhotos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun getDownloadedPhotos(): Flow<List<Photo>> {
        return photoDao.getDownloadedPhotos().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    suspend fun getPhotoById(id: Long): Photo? {
        return photoDao.getPhotoById(id)?.toDomain()
    }

    suspend fun insertPhoto(photo: Photo): Long {
        return photoDao.insertPhoto(photo.toEntity())
    }

    suspend fun updatePhoto(photo: Photo) {
        photoDao.updatePhoto(photo.toEntity())
    }

    suspend fun deletePhoto(photo: Photo) {
        photoDao.deletePhoto(photo.toEntity())
    }

    suspend fun deletePhotoById(id: Long) {
        photoDao.deletePhotoById(id)
    }
}
