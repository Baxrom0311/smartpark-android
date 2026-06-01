package com.smartpark.ui.client

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.ParkingRepository
import com.smartpark.data.model.ParkingLotDto
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LotsListUiState(
    val loading: Boolean = false,
    val lots: List<ParkingLotDto> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class LotsListViewModel @Inject constructor(
    private val repository: ParkingRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LotsListUiState(loading = true))
    val state: StateFlow<LotsListUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        if (_state.value.loading && _state.value.lots.isNotEmpty()) return
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            repository.listLots().fold(
                onSuccess = { lots ->
                    _state.update { it.copy(loading = false, lots = lots, error = null) }
                },
                onFailure = { e ->
                    _state.update {
                        it.copy(loading = false, error = e.message ?: "Xatolik")
                    }
                }
            )
        }
    }
}
