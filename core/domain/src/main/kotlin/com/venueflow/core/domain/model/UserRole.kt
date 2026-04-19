package com.venueflow.core.domain.model

enum class UserRole(val key: String) {
    ATTENDEE("attendee"),
    STAFF("staff"),
    VENDOR("vendor"),
    EVENT_ADMIN("event_admin"),
    STADIUM_OWNER("stadium_owner");

    companion object {
        fun fromString(key: String): UserRole {
            return entries.find { it.key == key } ?: ATTENDEE
        }
    }
}
