package com.aiknowledgevault.backend.service

import org.springframework.stereotype.Service

@Service
class AiService {
    fun summarize(content: String): String {
        val normalized = content.trim().replace(Regex("\\s+"), " ")
        return normalized.take(280).let {
            if (normalized.length > 280) "$it..." else it
        }
    }

    fun tags(content: String): List<String> {
        val stopWords = setOf("the", "and", "for", "with", "this", "that", "from", "have", "your", "about")
        return content
            .lowercase()
            .split(Regex("[^a-z0-9]+"))
            .filter { it.length > 3 && it !in stopWords }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .take(5)
            .map { it.key.replaceFirstChar(Char::titlecase) }
            .ifEmpty { listOf("Knowledge", "Note") }
    }

    fun ask(content: String, question: String): String {
        val terms = question.lowercase().split(Regex("[^a-z0-9]+")).filter { it.length > 3 }
        val bestSentence = content
            .split(Regex("(?<=[.!?])\\s+"))
            .maxByOrNull { sentence ->
                terms.count { sentence.lowercase().contains(it) }
            }

        return if (bestSentence.isNullOrBlank()) {
            "I could not find a confident answer in this note yet."
        } else {
            "Based on your note: ${bestSentence.trim()}"
        }
    }
}

