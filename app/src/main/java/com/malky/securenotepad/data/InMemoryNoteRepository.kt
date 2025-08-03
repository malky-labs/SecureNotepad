package com.malky.securenotepad.data

import com.malky.securenotepad.domain.NoteRepository

class InMemoryNoteRepository : NoteRepository {
    private val notes = mutableListOf<String>()

    override suspend fun saveNote(text: String) {
        notes.add(text)
    }
}
