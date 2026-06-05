package com.smartpark.ui.client

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.ParkingRepository
import com.smartpark.data.SseClient
import com.smartpark.data.model.ParkingSlotDto
import com.smartpark.data.model.ReservationDto
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LotDetailUiState(
    val lotId: Int,
    val lotName: String = "",
    val loading: Boolean = false,
    val slots: List<ParkingSlotDto> = emptyList(),
    val reserving: Boolean = false,
    val pendingReservationId: Int? = null,
    val error: String? = null
)

@HiltViewModel
class LotDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: ParkingRepository,
    private val sseClient: SseClient
) : ViewModel() {

    private val lotId: Int = checkNotNull(savedStateHandle.get<Int>("lotId")) {
        "lotId nav arg required"
    }

    private val _state = MutableStateFlow(LotDetailUiState(lotId = lotId, loading = true))
    val state: StateFlow<LotDetailUiState> = _state.asStateFlow()

    init {
        load()
        observeStream()
    }

    fun load() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            repository.getLot(lotId).onSuccess { lot ->
                _state.update { it.copy(lotName = lot.name) }
            }
            repository.listSlots(lotId).fold(
                onSuccess = { slots ->
                    _state.update { it.copy(loading = false, slots = slots.sortedBy { s -> s.slotNumber }) }
                },
                onFailure = { e ->
                    _state.update { it.copy(loading = false, error = e.message ?: "Xatolik") }
                }
            )
        }
    }

    private fun observeStream() {
        viewModelScope.launch {
            sseClient.observeLot(lotId)
                .catch { /* connection drops are non-fatal; UI shows last known data */ }
                .collect { event ->
                    _state.update { current ->
                        val merged = current.slots.map { s ->
                            if (s.id == event.slotId) s.copy(
                                status = event.status,
                                lastDistanceCm = event.distanceCm ?: s.lastDistanceCm
                            ) else s
                        }
                        current.copy(slots = merged)
                    }
                }
        }
    }

    fun reserve(slotId: Int, onReserved: (ReservationDto) -> Unit) {
        if (_state.value.reserving) return
        _state.update { it.copy(reserving = true, error = null) }
        viewModelScope.launch {
            repository.reserve(slotId).fold(
                onSuccess = { reservation ->
                    _state.update {
                        it.copy(reserving = false, pendingReservationId = reservation.id)
                    }
                    onReserved(reservation)
                },
                onFailure = { e ->
                    _state.update {
                        it.copy(reserving = false, error = e.message ?: "Bron qilib bo'lmadi")
                    }
                }
            )
        }
    }

    fun consumeError() = _state.update { it.copy(error = null) }
}
