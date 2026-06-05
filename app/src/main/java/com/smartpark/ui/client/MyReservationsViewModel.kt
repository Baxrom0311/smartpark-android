package com.smartpark.ui.client

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.ParkingRepository
import com.smartpark.data.model.ReservationDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MyReservationsUiState(
    val loading: Boolean = false,
    val reservations: List<ReservationDto> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class MyReservationsViewModel @Inject constructor(
    private val repository: ParkingRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MyReservationsUiState(loading = true))
    val state: StateFlow<MyReservationsUiState> = _state

    init {
        loadReservations()
    }

    fun loadReservations() {
        if (_state.value.loading && _state.value.reservations.isNotEmpty()) return
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            repository.myReservations()
                .onSuccess { list ->
                    _state.update { it.copy(loading = false, reservations = list) }
                }
                .onFailure { e ->
                    _state.update { it.copy(loading = false, error = e.message ?: "Xatolik") }
                }
        }
    }
}
