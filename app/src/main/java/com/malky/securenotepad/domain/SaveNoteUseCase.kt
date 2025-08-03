package com.malky.securenotepad.domain

fun interface SaveNoteUseCase {
    suspend operator fun invoke(note: String)
}

class SaveNoteUseCaseImpl(
    private val repository: NoteRepository
) : SaveNoteUseCase {
    override suspend fun invoke(note: String) {
        repository.saveNote(note)
    }
}
