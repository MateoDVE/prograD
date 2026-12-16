package com.calyrsoft.ucbp1.features.camera.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "photos")
data class PhotoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val uri: String,
    val fileName: String,
    val capturedDate: Long,
    val downloadedPath: String? = null,
    val downloadedDate: Long? = null
)

