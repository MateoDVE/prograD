package com.calyrsoft.ucbp1.features.camera.domain.model

data class Photo(
    val id: Long = 0,
    val uri: String,
    val fileName: String,
    val capturedDate: Long,
    val downloadedPath: String? = null,
    val downloadedDate: Long? = null
)

