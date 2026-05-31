package com.example.mynotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NoteViewModel : ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    init {
        val currentTime = System.currentTimeMillis()
        _notes.value = listOf(
            Note(1, "Купить продукты", "Хлеб, молоко, яйца", currentTime),
            Note(2, "Домашка по Compose", "LazyColumn + навигация", currentTime),
            Note(3, "Позвонить другу", "В 19:00 обсудить проект", currentTime)
        )
    }

    fun addNote(title: String, content: String) {
        viewModelScope.launch {
            val newNote = Note(
                id = (_notes.value.maxOfOrNull { it.id } ?: 0) + 1,
                title = title,
                content = content,
                timestamp = System.currentTimeMillis()
            )
            _notes.value = _notes.value + newNote
        }
    }

    fun deleteNote(id: Int) {
        viewModelScope.launch {
            _notes.value = _notes.value.filter { it.id != id }
        }
    }
}
