package com.example.firstapponkotlin.data.dao

import androidx.room.*
import com.example.firstapponkotlin.data.entity.GalleryItem
import kotlinx.coroutines.flow.Flow

@Dao
interface GalleryItemDao {
    @Insert
    suspend fun insert(item: GalleryItem)

    @Delete
    suspend fun delete(item: GalleryItem)

    @Query("SELECT * FROM gallery_items WHERE userId = :userId ORDER BY timestamp DESC")
    fun getGalleryForUser(userId: Int): Flow<List<GalleryItem>>
}