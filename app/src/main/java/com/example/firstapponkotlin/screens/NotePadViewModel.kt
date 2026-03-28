package com.example.firstapponkotlin.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapponkotlin.data.dao.NoteDao
import com.example.firstapponkotlin.data.entity.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class NotePadViewModel(
    private val noteDao: NoteDao
) : ViewModel() {

    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()

    fun insertNote(title: String, content: String) {
        viewModelScope.launch {
            val note = Note(
                title = title,
                content = content
            )
            noteDao.insert(note)
        }
    }

    fun updateNote(id: Int, title: String, content: String) {
        viewModelScope.launch {
            val note = Note(
                id = id,
                title = title,
                content = content
            )
            noteDao.update(note)
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            noteDao.delete(note)
        }
    }
}