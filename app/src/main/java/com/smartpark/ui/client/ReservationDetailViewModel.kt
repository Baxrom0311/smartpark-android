package com.smartpark.ui.client

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.ParkingRepository
import com.smartpark.data.model.ReservationDto
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ReservationDetailUiState(
    val reservationId: Int,
    val loading: Boolean = false,
    val reservation: ReservationDto? = null,
    val tickMillis: Long = System.currentTimeMillis(),
    val ending: Boolean = false,
    val finalCost: Int? = null,
    val error: String? = null
)

@HiltViewModel
class ReservationDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: ParkingRepository
) : ViewModel() {

    private val reservationId: Int = checkNotNull(savedStateHandle.get<Int>("reservationId")) {
        "reservationId nav arg required"
    }

    private val _state = MutableStateFlow(
        ReservationDetailUiState(reservationId = reservationId, loading = true)
    )
    val state: StateFlow<ReservationDetailUiState> = _state.asStateFlow()

    init {
        load()
        startTicker()
    }

    fun load() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            repository.reservationDetail(reservationId).fold(
                onSuccess = { res ->
                    _state.update { it.copy(loading = false, reservation = res) }
                },
                onFailure = { e ->
                    _state.update { it.copy(loading = false, error = e.message ?: "Xatolik") }
                }
            )
        }
    }

    private fun startTicker() {
        viewModelScope.launch {
            while (true) {
                _state.update { it.copy(tickMillis = System.currentTimeMillis()) }
                delay(1_000)
            }
        }
    }

    fun endReservation() {
        if (_state.value.ending) return
        _state.update { it.copy(ending = true, error = null) }
        viewModelScope.launch {
            repository.endReservation(reservationId).fold(
                onSuccess = { res ->
                    _state.update {
                        it.copy(
                            ending = false,
                            reservation = res,
                            finalCost = res.totalCost
                        )
                    }
                },
                onFailure = { e ->
                    _state.update {
                        it.copy(ending = false, error = e.message ?: "Tugatib bo'lmadi")
                    }
                }
            )
        }
    }

    fun consumeError() = _state.update { it.copy(error = null) }
    fun consumeFinalCost() = _state.update { it.copy(finalCost = null) }
}
