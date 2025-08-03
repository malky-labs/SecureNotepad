package com.malky.securenotepad.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class EncryptedNoteEntity(
    @PrimaryKey val id: String,
    val content: String
)
