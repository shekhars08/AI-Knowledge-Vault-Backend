package com.aiknowledgevault.backend.dto

import jakarta.validation.constraints.NotBlank

data class SummarizeRequest(
    @field:NotBlank val content: String
)

data class SummarizeResponse(
    val summary: String
)

data class TagsRequest(
    @field:NotBlank val content: String
)

data class TagsResponse(
    val tags: List<String>
)

data class AskRequest(
    @field:NotBlank val content: String,
    @field:NotBlank val question: String
)

data class AskResponse(
    val answer: String
)

