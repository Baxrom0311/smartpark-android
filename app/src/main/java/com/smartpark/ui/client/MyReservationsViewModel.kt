package com.smartpark.ui.client

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartpark.data.ParkingRepository
import com.smartpark.data.model.ReservationDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyReservationsViewModel @Inject constructor(
    private val repository: ParkingRepository
) : ViewModel() {

    private val _reservations = MutableStateFlow<List<ReservationDto>>(emptyList())
    val reservations: StateFlow<List<ReservationDto>> = _reservations

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    init {
        loadReservations()
    }

    fun loadReservations() {
        viewModelScope.launch {
            _loading.value = true
            repository.myReservations()
                .onSuccess { _reservations.value = it }
                .onFailure { it.printStackTrace() }
            _loading.value = false
        }
    }
}
