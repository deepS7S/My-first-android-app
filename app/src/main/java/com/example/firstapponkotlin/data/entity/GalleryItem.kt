package com.example.firstapponkotlin.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gallery_items")
data class GalleryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int,
    val imagePath: String,
    val description: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)