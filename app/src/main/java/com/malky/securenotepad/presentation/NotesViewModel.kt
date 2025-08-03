package com.malky.securenotepad.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.malky.securenotepad.domain.SaveNoteUseCase
import kotlinx.coroutines.launch

class NotesViewModel(
    private val saveNoteUseCase: SaveNoteUseCase
) : ViewModel() {

    var noteText by mutableStateOf("")
        private set

    fun onNoteChanged(newText: String) {
        noteText = newText
    }

    fun saveNote() {
        viewModelScope.launch {
            saveNoteUseCase(noteText)
            noteText = ""
        }
    }
}
