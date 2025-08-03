package com.malky.securenotepad.data

interface NoteRepository {
    suspend fun save(note: Note)
    suspend fun get(id: String): Note?
}
