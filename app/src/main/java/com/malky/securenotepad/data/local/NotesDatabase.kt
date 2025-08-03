package com.malky.securenotepad.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [EncryptedNoteEntity::class], version = 1, exportSchema = false)
abstract class NotesDatabase : RoomDatabase() {
    abstract fun notesDao(): NotesDao
}
