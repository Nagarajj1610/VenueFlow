package com.venueflow.feature.attendee.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.venueflow.core.domain.model.HelpRequest
import com.venueflow.core.domain.model.HelpType
import com.venueflow.core.domain.repository.HelpRequestRepository
import com.venueflow.core.domain.repository.UserRepository
import com.venueflow.core.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class HelpViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val helpRepository: HelpRequestRepository
) : ViewModel() {

    private val _submissionState = MutableStateFlow<UiState<Unit>?>(null)
    val submissionState: StateFlow<UiState<Unit>?> = _submissionState

    fun submitHelp(type: HelpType, seat: String, zone: String) {
        val userId = userRepository.getCurrentUserId() ?: return
        val request = HelpRequest(
            id = UUID.randomUUID().toString(),
            userId = userId,
            userName = "Attendee", // Would fetch actual name from user profile
            seatNumber = seat,
            zone = zone,
            type = type
        )

        viewModelScope.launch {
            _submissionState.value = UiState.Loading
            val result = helpRepository.submitHelpRequest(request)
            if (result.isSuccess) {
                _submissionState.value = UiState.Success(Unit)
            } else {
                _submissionState.value = UiState.Error(result.exceptionOrNull()?.message ?: "Failed to submit")
            }
        }
    }
}
