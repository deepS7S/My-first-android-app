package com.example.firstapponkotlin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapponkotlin.repository.UserRepository
import com.example.firstapponkotlin.data.entity.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val repository: UserRepository
) : ViewModel() {

    private val _allUsers = MutableStateFlow<List<User>>(emptyList())
    val allUsers: StateFlow<List<User>> = _allUsers.asStateFlow()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadAllUsers()
    }

    fun loadAllUsers() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.allUsers.collect { users ->
                    _allUsers.value = users
                    _isLoading.value = false
                }
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки: ${e.message}"
                _isLoading.value = false
            }
        }
    }

    fun insertUser(user: User) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.insertUser(user)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка сохранения: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateUser(user: User) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.updateUser(user)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка обновления: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun deleteUser(user: User) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.deleteUser(user)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка удаления: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    suspend fun getUserById(userId: Int): User? {
        return repository.getUserById(userId)
    }

    fun loadUserWithDetails(userId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val user = repository.getUserById(userId)
                _currentUser.value = user
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки деталей: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}