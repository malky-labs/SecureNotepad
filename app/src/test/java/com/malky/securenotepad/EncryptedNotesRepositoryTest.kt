package com.malky.securenotepad

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.malky.securenotepad.data.crypto.EncryptionManager
import com.malky.securenotepad.data.local.NotesDatabase
import com.malky.securenotepad.data.remote.NoteRemoteDataSource
import com.malky.securenotepad.data.repository.EncryptedNotesRepository
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class EncryptedNotesRepositoryTest {
    private lateinit var db: NotesDatabase
    private lateinit var repo: EncryptedNotesRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        db = Room.inMemoryDatabaseBuilder(context, NotesDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val dao = db.notesDao()
        val remote = InMemoryRemote()
        val encryption = EncryptionManager()
        repo = EncryptedNotesRepository(dao, remote, encryption)
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun saveAndRetrieveNote_returnsOriginalText() {
        repo.saveNote("1", "Hello World")
        val result = repo.getNote("1")
        assertEquals("Hello World", result)
    }

    @Test(expected = IllegalArgumentException::class)
    fun saveNote_rejectsTooLongText() {
        val longText = "a".repeat(1001)
        repo.saveNote("1", longText)
    }

    @Test(expected = IllegalArgumentException::class)
    fun saveNote_rejectsDisallowedChars() {
        repo.saveNote("1", "bad<note>")
    }

    @Test
    fun retrievesFromRemoteWhenLocalMissing() {
        repo.saveNote("1", "Remote Note")
        db.clearAllTables()
        val result = repo.getNote("1")
        assertEquals("Remote Note", result)
    }

    private class InMemoryRemote : NoteRemoteDataSource {
        private val storage = mutableMapOf<String, String>()
        override fun save(id: String, encryptedContent: String) {
            storage[id] = encryptedContent
        }
        override fun get(id: String): String? = storage[id]
    }
}
