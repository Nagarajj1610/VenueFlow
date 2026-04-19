package com.venueflow.core.domain.model

data class Ticket(
    val id: String = "",
    val userId: String = "",
    val eventName: String = "",
    val date: String = "",
    val venue: String = "",
    val block: String = "",
    val row: String = "",
    val seat: String = "",
    val entryTimeSlot: String = "",
    val qrCodeJwt: String = ""
)

data class HelpRequest(
    val id: String = "",
    val userId: String = "",
    val userName: String = "",
    val seatNumber: String = "",
    val zone: String = "",
    val type: HelpType = HelpType.GENERAL,
    val timestamp: Long = System.currentTimeMillis(),
    val status: HelpStatus = HelpStatus.OPEN,
    val assignedStaffId: String? = null
)

enum class HelpType {
    GENERAL, MEDICAL, LOST_ITEM, ACCESSIBILITY, SECURITY, EMERGENCY
}

enum class HelpStatus {
    OPEN, ASSIGNED, RESOLVED
}

data class FoodItem(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val stallId: String = "",
    val isAvailable: Boolean = true
)

data class Order(
    val id: String = "",
    val userId: String = "",
    val stallId: String = "",
    val items: List<FoodItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val seatNumber: String = "",
    val deliveryMode: DeliveryMode = DeliveryMode.COUNTER_PICKUP,
    val status: OrderStatus = OrderStatus.PLACED,
    val pickupToken: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

enum class DeliveryMode {
    SEAT_DELIVERY, COUNTER_PICKUP
}

enum class OrderStatus {
    PLACED, CONFIRMED, PREPARING, READY, OUT_FOR_DELIVERY, COMPLETED
}
