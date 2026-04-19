package com.venueflow.feature.attendee.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.venueflow.core.ui.common.UiState
import com.venueflow.feature.attendee.viewmodel.AttendeeDashboardViewModel

@Composable
fun AttendeeDashboardScreen(
    viewModel: AttendeeDashboardViewModel
) {
    val ticketState by viewModel.ticketState.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Welcome to VenueFlow",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            when (val state = ticketState) {
                is UiState.Loading -> CircularProgressIndicator()
                is UiState.Success -> {
                    val ticket = state.data
                    if (ticket != null) {
                        TicketCard(ticket = ticket)
                    } else {
                        Text("No ticket found for this event.")
                    }
                }
                is UiState.Error -> Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Composable
fun TicketCard(ticket: com.venueflow.core.domain.model.Ticket) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(ticket.eventName, style = MaterialTheme.typography.titleLarge)
            Text(ticket.venue, style = MaterialTheme.typography.bodyMedium)
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Block", style = MaterialTheme.typography.labelSmall)
                    Text(ticket.block, style = MaterialTheme.typography.bodyLarge)
                }
                Column {
                    Text("Row", style = MaterialTheme.typography.labelSmall)
                    Text(ticket.row, style = MaterialTheme.typography.bodyLarge)
                }
                Column {
                    Text("Seat", style = MaterialTheme.typography.labelSmall)
                    Text(ticket.seat, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
