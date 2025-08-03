package com.malky.securenotepad

import com.malky.securenotepad.data.Encryption
import com.malky.securenotepad.data.Note
import com.malky.securenotepad.data.NoteRepository
import com.malky.securenotepad.data.NoteService
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class NoteServiceTest {

    private val repository = mockk<NoteRepository>(relaxed = true)
    private val encryption = mockk<Encryption>()
    private val service = NoteService(repository, encryption)

    @Test
    fun `save encrypts content before storing`() = runBlocking {
        coEvery { encryption.encrypt("secret") } returns "enc"

        service.save("1", "secret")

        coVerify { repository.save(Note("1", "enc")) }
    }

    @Test
    fun `get decrypts content after retrieval`() = runBlocking {
        coEvery { repository.get("1") } returns Note("1", "enc")
        coEvery { encryption.decrypt("enc") } returns "secret"

        val result = service.get("1")

        assertEquals("secret", result)
    }
}
