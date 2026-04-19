package com.venueflow.feature.attendee.ui.help

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.venueflow.core.domain.model.HelpType
import com.venueflow.core.ui.common.UiState
import com.venueflow.feature.attendee.viewmodel.HelpViewModel

@Composable
fun HelpScreen(
    viewModel: HelpViewModel,
    userSeat: String,
    userZone: String
) {
    val submissionState by viewModel.submissionState.collectAsState()
    var selectedType by remember { mutableStateOf(HelpType.GENERAL) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Request Help", style = MaterialTheme.typography.headlineLarge)
        Text("Location: $userSeat ($userZone)", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(32.dp))

        HelpType.values().filter { it != HelpType.EMERGENCY }.forEach { type ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                RadioButton(
                    selected = selectedType == type,
                    onClick = { selectedType = type }
                )
                Text(type.name, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { viewModel.submitHelp(selectedType, userSeat, userZone) },
            modifier = Modifier.fillMaxWidth().height(72.dp), // 72dp min tap target as requested
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text("SUBMIT HELP REQUEST")
        }

        when (val state = submissionState) {
            is UiState.Loading -> CircularProgressIndicator(modifier = Modifier.padding(16.dp))
            is UiState.Success -> Text("Help is on the way!", color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(16.dp))
            is UiState.Error -> Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
            else -> {}
        }
    }
}
