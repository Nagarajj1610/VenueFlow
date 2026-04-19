package com.venueflow.core.domain.model

data class VenueContext(
    val userId: String,
    val seat: String,
    val bleZone: String,
    val currentTime: String,
    val eventSchedule: String,
    val crowdDensity: Map<String, String>,
    val stallQueues: Map<String, Int>,
    val exitTokenStatus: String
)
