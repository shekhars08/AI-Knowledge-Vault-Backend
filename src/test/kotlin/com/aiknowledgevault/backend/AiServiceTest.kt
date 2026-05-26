package com.aiknowledgevault.backend

import com.aiknowledgevault.backend.service.AiService
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AiServiceTest {
    private val service = AiService()

    @Test
    fun `tags returns useful keywords`() {
        val tags = service.tags("Kotlin Compose notes with Kotlin Room offline storage")

        assertTrue("Kotlin" in tags)
        assertTrue("Compose" in tags)
    }

    @Test
    fun `ask returns matching sentence`() {
        val answer = service.ask(
            content = "Room stores notes offline. Retrofit calls the backend.",
            question = "Where are notes stored?"
        )

        assertEquals("Based on your note: Room stores notes offline.", answer)
    }
}

