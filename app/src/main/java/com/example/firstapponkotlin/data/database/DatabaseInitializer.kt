package com.example.firstapponkotlin.data.database

import android.content.Context
import com.example.firstapponkotlin.data.entity.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object DatabaseInitializer {
    suspend fun init(context: Context) {
        withContext(Dispatchers.IO) {
            val db = AppDatabase.getDatabase(context)
            val userDao = db.userDao()

            if (userDao.getUsersCount() == 0) {
                val admin = User(
                    fullName = "Admin",
                    email = "admin@example.com",
                    password = "admin",
                    isAdmin = true
                )
                userDao.insertUser(admin)
            }
        }
    }
}