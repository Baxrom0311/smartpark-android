package com.smartpark.ui.owner

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.ParkingRepository
import com.smartpark.data.SseClient
import com.smartpark.data.model.LotStatsDto
import com.smartpark.data.model.ParkingSlotDto
import com.smartpark.data.model.ReservationDto
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OwnerLotStatsUiState(
    val lotId: Int,
    val loading: Boolean = false,
    val stats: LotStatsDto? = null,
    val slots: List<ParkingSlotDto> = emptyList(),
    val history: List<ReservationDto> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class OwnerLotStatsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: ParkingRepository,
    private val sseClient: SseClient
) : ViewModel() {

    private val lotId: Int = checkNotNull(savedStateHandle.get<Int>("lotId")) {
        "lotId nav arg required"
    }

    private val _state = MutableStateFlow(OwnerLotStatsUiState(lotId = lotId, loading = true))
    val state: StateFlow<OwnerLotStatsUiState> = _state.asStateFlow()

    init {
        refresh()
        observeStream()
    }

    fun refresh() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            val statsDeferred = async { repository.ownerStats(lotId) }
            val historyDeferred = async { repository.ownerHistory(lotId) }
            val slotsDeferred = async { repository.listSlots(lotId) }
            val statsResult = statsDeferred.await()
            val historyResult = historyDeferred.await()
            val slotsResult = slotsDeferred.await()

            val firstError = listOf<Result<*>>(statsResult, historyResult, slotsResult)
                .firstOrNull { it.isFailure }
                ?.exceptionOrNull()

            _state.update {
                it.copy(
                    loading = false,
                    stats = statsResult.getOrNull() ?: it.stats,
                    slots = slotsResult.getOrNull()?.sortedBy { s -> s.slotNumber } ?: it.slots,
                    history = historyResult.getOrNull().orEmpty(),
                    error = firstError?.message
                )
            }
        }
    }

    private fun observeStream() {
        viewModelScope.launch {
            sseClient.observeLot(lotId)
                .catch { /* connection drops are non-fatal */ }
                .collect { event ->
                    _state.update { current ->
                        val mergedSlots = current.slots.map { s ->
                            if (s.id == event.slotId) s.copy(
                                status = event.status,
                                lastDistanceCm = event.distanceCm ?: s.lastDistanceCm
                            ) else s
                        }
                        // Recalculate counts from live slot data
                        val free = mergedSlots.count { it.status == "free" }
                        val occupied = mergedSlots.count { it.status == "occupied" }
                        val reserved = mergedSlots.count { it.status == "reserved" }
                        val updatedStats = current.stats?.copy(
                            freeSlots = free,
                            occupiedSlots = occupied,
                            reservedSlots = reserved
                        )
                        current.copy(slots = mergedSlots, stats = updatedStats)
                    }
                }
        }
    }
}
