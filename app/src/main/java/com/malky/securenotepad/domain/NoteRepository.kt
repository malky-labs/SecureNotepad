package com.malky.securenotepad.domain

interface NoteRepository {
    suspend fun saveNote(text: String)
}
