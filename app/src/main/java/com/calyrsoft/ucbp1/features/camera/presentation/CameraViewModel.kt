package com.calyrsoft.ucbp1.features.camera.presentation

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.camera.data.repository.PhotoRepository
import com.calyrsoft.ucbp1.features.camera.domain.model.Photo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SavePhotoState {
    object Idle : SavePhotoState()
    object Loading : SavePhotoState()
    data class Success(val photoId: Long) : SavePhotoState()
    data class Error(val message: String) : SavePhotoState()
}

class CameraViewModel(
    private val photoRepository: PhotoRepository
) : ViewModel() {

    private val _savePhotoState = MutableStateFlow<SavePhotoState>(SavePhotoState.Idle)
    val savePhotoState: StateFlow<SavePhotoState> = _savePhotoState.asStateFlow()

    private val _allPhotos = MutableStateFlow<List<Photo>>(emptyList())
    val allPhotos: StateFlow<List<Photo>> = _allPhotos.asStateFlow()

    init {
        loadAllPhotos()
    }

    private fun loadAllPhotos() {
        viewModelScope.launch {
            photoRepository.getAllPhotos().collect { photos ->
                _allPhotos.value = photos
            }
        }
    }

    fun savePhoto(uri: Uri, fileName: String) {
        viewModelScope.launch {
            try {
                _savePhotoState.value = SavePhotoState.Loading

                val photo = Photo(
                    uri = uri.toString(),
                    fileName = fileName,
                    capturedDate = System.currentTimeMillis()
                )

                val photoId = photoRepository.insertPhoto(photo)
                _savePhotoState.value = SavePhotoState.Success(photoId)
            } catch (e: Exception) {
                _savePhotoState.value = SavePhotoState.Error(e.message ?: "Error al guardar la foto")
            }
        }
    }

    fun deletePhoto(photo: Photo) {
        viewModelScope.launch {
            try {
                photoRepository.deletePhoto(photo)
            } catch (e: Exception) {
                // Manejar error
            }
        }
    }

    fun resetSaveState() {
        _savePhotoState.value = SavePhotoState.Idle
    }
}
