package com.example.firstapponkotlin.repository

import androidx.annotation.WorkerThread
import com.example.firstapponkotlin.data.dao.UserDao
import com.example.firstapponkotlin.data.entity.User
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {

    val allUsers: Flow<List<User>> = userDao.getAllUsers()

    @WorkerThread
    suspend fun insertUser(user: User) {
        userDao.insertUser(user)
    }

    @WorkerThread
    suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }

    @WorkerThread
    suspend fun deleteUser(user: User) {
        userDao.deleteUser(user)
    }

    suspend fun getUserById(userId: Int): User? {
        return userDao.getUserById(userId)
    }
    suspend fun login(emailOrUsername: String, password: String): User? {
        return userDao.loginByEmail(emailOrUsername, password) ?: userDao.loginByUsername(emailOrUsername, password)
    }
}