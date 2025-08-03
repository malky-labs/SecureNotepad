package com.malky.securenotepad.data

class NoteService(
    private val repository: NoteRepository,
    private val encryption: Encryption
) {
    suspend fun save(id: String, content: String) {
        val encrypted = encryption.encrypt(content)
        repository.save(Note(id, encrypted))
    }

    suspend fun get(id: String): String? {
        val note = repository.get(id) ?: return null
        return encryption.decrypt(note.content)
    }
}
