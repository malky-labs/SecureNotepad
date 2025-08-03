package com.malky.securenotepad.data.repository

import com.malky.securenotepad.data.crypto.EncryptionManager
import com.malky.securenotepad.data.local.EncryptedNoteEntity
import com.malky.securenotepad.data.local.NotesDao
import com.malky.securenotepad.data.remote.NoteRemoteDataSource

class EncryptedNotesRepository(
    private val dao: NotesDao,
    private val remote: NoteRemoteDataSource,
    private val encryption: EncryptionManager
) {

    fun saveNote(id: String, text: String) {
        validate(text)
        val encrypted = encryption.encrypt(text)
        dao.insert(EncryptedNoteEntity(id, encrypted))
        remote.save(id, encrypted)
    }

    fun getNote(id: String): String? {
        val local = dao.getById(id)?.content
        val encrypted = local ?: remote.get(id)
        return encrypted?.let { encryption.decrypt(it) }
    }

    private fun validate(text: String) {
        require(text.length <= MAX_LENGTH) { "Text too long" }
        require(!DISALLOWED.containsMatchIn(text)) { "Text contains invalid characters" }
    }

    companion object {
        private const val MAX_LENGTH = 1000
        private val DISALLOWED = Regex("[<>]")
    }
}
