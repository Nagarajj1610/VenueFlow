package com.venueflow.feature.attendee.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.venueflow.core.domain.model.Ticket
import com.venueflow.core.domain.repository.TicketRepository
import com.venueflow.core.domain.repository.UserRepository
import com.venueflow.core.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AttendeeDashboardViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val ticketRepository: TicketRepository
) : ViewModel() {

    private val _ticketState = MutableStateFlow<UiState<Ticket?>>(UiState.Loading)
    val ticketState: StateFlow<UiState<Ticket?>> = _ticketState.asStateFlow()

    init {
        loadTicket()
    }

    private fun loadTicket() {
        val userId = userRepository.getCurrentUserId() ?: return
        viewModelScope.launch {
            ticketRepository.getTicketForUser(userId)
                .onEach { ticket ->
                    _ticketState.value = UiState.Success(ticket)
                }
                .catch { e ->
                    _ticketState.value = UiState.Error(e.message ?: "Unknown error")
                }
                .collect()
        }
    }
}
