package com.venueflow.core.network.gemini

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import com.venueflow.core.domain.model.VenueContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VenueAssistant @Inject constructor(
    private val generativeModel: GenerativeModel
) {
    suspend fun queryAssistant(userMessage: String, context: VenueContext): String {
        val systemPrompt = """
            You are VenueAssist, the smart in-venue assistant for VenueFlow.
            You have real-time context about the attendee and venue. Be concise, helpful, friendly.
            Current context:
            - Attendee seat: ${context.seat}
            - Estimated position: ${context.bleZone}
            - Time: ${context.currentTime}
            - Event schedule: ${context.eventSchedule}
            - Crowd density by block: ${context.crowdDensity}
            - Food stall queue lengths (orders): ${context.stallQueues}
            - Exit token status: ${context.exitTokenStatus}
            
            For any query involving a lost child or medical emergency, respond with:
            ACTION:EMERGENCY and then your message. The app will trigger an alert.
        """.trimIndent()

        val response = generativeModel.generateContent(
            content {
                text(systemPrompt)
                text("User: $userMessage")
            }
        )

        return response.text ?: "Sorry, I couldn't process that request."
    }
}
