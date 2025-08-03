package com.malky.securenotepad.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.malky.securenotepad.domain.SaveNoteUseCase

class NotesViewModelFactory(
    private val saveNoteUseCase: SaveNoteUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotesViewModel(saveNoteUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
