package com.malky.securenotepadpro.data

import android.content.Context
import androidx.room.Room
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow

class NoteRepository(context: Context) {
    private val db = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "notes.db"
    ).build()
    private val dao = db.noteDao()
    private val firestore = FirebaseFirestore.getInstance()

    fun getNotes(): Flow<List<Note>> = dao.getNotes()

    suspend fun insert(note: Note) {
        val id = dao.insert(note)
        firestore.collection("notes").document(id.toString())
            .set(note.copy(id = id.toInt()))
    }

    suspend fun delete(note: Note) {
        dao.delete(note)
        firestore.collection("notes").document(note.id.toString()).delete()
    }
}
