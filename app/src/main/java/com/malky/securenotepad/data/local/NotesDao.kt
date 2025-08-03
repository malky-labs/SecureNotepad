package com.malky.securenotepad.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface NotesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(note: EncryptedNoteEntity)

    @Query("SELECT * FROM notes WHERE id = :id LIMIT 1")
    fun getById(id: String): EncryptedNoteEntity?

    @Query("DELETE FROM notes")
    fun clear()
}
