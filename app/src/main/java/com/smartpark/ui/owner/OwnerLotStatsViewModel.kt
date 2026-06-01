package com.smartpark.ui.owner

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.ParkingRepository
import com.smartpark.data.model.LotStatsDto
import com.smartpark.data.model.ReservationDto
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OwnerLotStatsUiState(
    val lotId: Int,
    val loading: Boolean = false,
    val stats: LotStatsDto? = null,
    val history: List<ReservationDto> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class OwnerLotStatsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: ParkingRepository
) : ViewModel() {

    private val lotId: Int = checkNotNull(savedStateHandle.get<Int>("lotId")) {
        "lotId nav arg required"
    }

    private val _state = MutableStateFlow(OwnerLotStatsUiState(lotId = lotId, loading = true))
    val state: StateFlow<OwnerLotStatsUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            val statsDeferred = async { repository.ownerStats(lotId) }
            val historyDeferred = async { repository.ownerHistory(lotId) }
            val statsResult = statsDeferred.await()
            val historyResult = historyDeferred.await()

            val firstError = listOf<Result<*>>(statsResult, historyResult)
                .firstOrNull { it.isFailure }
                ?.exceptionOrNull()

            _state.update {
                it.copy(
                    loading = false,
                    stats = statsResult.getOrNull() ?: it.stats,
                    history = historyResult.getOrNull().orEmpty(),
                    error = firstError?.message
                )
            }
        }
    }
}
