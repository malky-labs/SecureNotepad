package com.malky.securenotepad.data.remote

import com.google.android.gms.tasks.Tasks
import com.google.firebase.firestore.FirebaseFirestore

class FirestoreNoteRemoteDataSource(
    private val firestore: FirebaseFirestore
) : NoteRemoteDataSource {

    override fun save(id: String, encryptedContent: String) {
        Tasks.await(
            firestore.collection("notes").document(id).set(mapOf("content" to encryptedContent))
        )
    }

    override fun get(id: String): String? {
        val snapshot = Tasks.await(
            firestore.collection("notes").document(id).get()
        )
        return snapshot.getString("content")
    }
}
