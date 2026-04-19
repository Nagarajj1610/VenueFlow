package com.venueflow.core.domain.repository

import com.venueflow.core.domain.model.*
import kotlinx.coroutines.flow.Flow

interface TicketRepository {
    fun getTicketForUser(userId: String): Flow<Ticket?>
    suspend fun saveTicketToWallet(ticket: Ticket): Result<Unit>
}

interface HelpRequestRepository {
    fun getHelpRequests(): Flow<List<HelpRequest>>
    suspend fun submitHelpRequest(request: HelpRequest): Result<Unit>
    suspend fun updateHelpStatus(requestId: String, status: HelpStatus): Result<Unit>
}

interface OrderRepository {
    fun getOrdersForStall(stallId: String): Flow<List<Order>>
    fun getOrdersForUser(userId: String): Flow<List<Order>>
    suspend fun placeOrder(order: Order): Result<Unit>
    suspend fun updateOrderStatus(orderId: String, status: OrderStatus): Result<Unit>
}
