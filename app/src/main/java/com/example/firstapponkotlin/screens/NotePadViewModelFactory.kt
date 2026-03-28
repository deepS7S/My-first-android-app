package com.example.firstapponkotlin.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.firstapponkotlin.data.dao.NoteDao

class NotePadViewModelFactory(
    private val noteDao: NoteDao,
    private val userId: Int
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotePadViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotePadViewModel(noteDao, userId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}