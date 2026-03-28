package com.example.firstapponkotlin.data.dao

import androidx.room.*
import com.example.firstapponkotlin.data.entity.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {


    @Insert
    suspend fun insertUser(user: User): Long

    @Update
    suspend fun updateUser(user: User)

    @Delete
    suspend fun deleteUser(user: User)

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Int): User?

    @Query("SELECT * FROM users WHERE email = :email AND password = :password")
    suspend fun login(email: String, password: String): User?

    @Query("SELECT * FROM users WHERE email = :email")
    suspend fun getUserByEmail(email: String): User?

    @Query("SELECT * FROM users ORDER BY id DESC")
    fun getAllUsers(): Flow<List<User>>


    @Query("SELECT * FROM users WHERE full_name LIKE '%' || :searchQuery || '%' OR email LIKE '%' || :searchQuery || '%'")
    fun searchUsers(searchQuery: String): Flow<List<User>>


    @Query("SELECT * FROM users WHERE age >= :minAge AND age <= :maxAge")
    fun getUsersByAgeRange(minAge: Int, maxAge: Int): Flow<List<User>>

    // Статистика
    @Query("SELECT COUNT(*) FROM users")
    suspend fun getTotalUsersCount(): Int

    @Query("SELECT AVG(age) FROM users WHERE age IS NOT NULL")
    suspend fun getAverageAge(): Double?


    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUsersCount(): Int

    @Query("SELECT * FROM users WHERE email = :login AND password = :password")
    suspend fun loginByEmail(login: String, password: String): User?

    @Query("SELECT * FROM users WHERE full_name = :login AND password = :password")
    suspend fun loginByUsername(login: String, password: String): User?

}