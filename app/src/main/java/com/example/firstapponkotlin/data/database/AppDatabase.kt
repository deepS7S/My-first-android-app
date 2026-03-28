package com.example.firstapponkotlin.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.firstapponkotlin.data.dao.*
import com.example.firstapponkotlin.data.entity.*

@Database(
    entities = [User::class, Note::class, GalleryItem::class],
    version = 2,  // увеличиваем версию, так как добавляем новые таблицы и поле userId в Note
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun noteDao(): NoteDao
    abstract fun galleryItemDao(): GalleryItemDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    // Для простоты используем destructive migration, чтобы не писать сложную миграцию.
                    // ВАЖНО: при этом старые заметки потеряются, но в учебном проекте это допустимо.
                    // Если хотите сохранить заметки, нужно написать миграцию (см. комментарий ниже).
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}