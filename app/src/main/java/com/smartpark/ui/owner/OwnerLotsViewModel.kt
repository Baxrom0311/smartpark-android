package com.smartpark.ui.owner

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

data class OwnerLotsUiState(
    val loading: Boolean = false,
    val lots: List<ParkingLotDto> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class OwnerLotsViewModel @Inject constructor(
    private val repository: ParkingRepository
) : ViewModel() {

    private val _state = MutableStateFlow(OwnerLotsUiState(loading = true))
    val state: StateFlow<OwnerLotsUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            repository.ownerLots().fold(
                onSuccess = { lots ->
                    _state.update { it.copy(loading = false, lots = lots) }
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
