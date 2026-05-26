package com.aiknowledgevault.backend.controller

import com.aiknowledgevault.backend.dto.AskRequest
import com.aiknowledgevault.backend.dto.AskResponse
import com.aiknowledgevault.backend.dto.SummarizeRequest
import com.aiknowledgevault.backend.dto.SummarizeResponse
import com.aiknowledgevault.backend.dto.TagsRequest
import com.aiknowledgevault.backend.dto.TagsResponse
import com.aiknowledgevault.backend.service.AiService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/ai")
class AiController(
    private val aiService: AiService
) {
    @PostMapping("/summarize")
    fun summarize(@Valid @RequestBody request: SummarizeRequest): SummarizeResponse {
        return SummarizeResponse(summary = aiService.summarize(request.content))
    }

    @PostMapping("/tags")
    fun tags(@Valid @RequestBody request: TagsRequest): TagsResponse {
        return TagsResponse(tags = aiService.tags(request.content))
    }

    @PostMapping("/ask")
    fun ask(@Valid @RequestBody request: AskRequest): AskResponse {
        return AskResponse(answer = aiService.ask(request.content, request.question))
    }
}

