package com.smartpark.data

import com.smartpark.data.api.SmartParkApi
import com.smartpark.data.model.CreateReservationRequest
import com.smartpark.data.model.LotStatsDto
import com.smartpark.data.model.ParkingLotDto
import com.smartpark.data.model.ParkingSlotDto
import com.smartpark.data.model.ReservationDto
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ParkingRepository @Inject constructor(
    private val api: SmartParkApi
) {
    suspend fun listLots(): Result<List<ParkingLotDto>> =
        runCatching { api.getParkingLots() }

    suspend fun getLot(lotId: Int): Result<ParkingLotDto> =
        runCatching { api.getLot(lotId) }

    suspend fun listSlots(lotId: Int): Result<List<ParkingSlotDto>> =
        runCatching { api.getSlots(lotId) }

    suspend fun reserve(slotId: Int): Result<ReservationDto> =
        runCatching { api.createReservation(CreateReservationRequest(slotId)) }

    suspend fun endReservation(id: Int): Result<ReservationDto> =
        runCatching { api.endReservation(id) }

    suspend fun myReservations(): Result<List<ReservationDto>> =
        runCatching { api.myReservations() }

    suspend fun reservationDetail(id: Int): Result<ReservationDto> =
        runCatching { api.reservationDetail(id) }

    suspend fun ownerLots(): Result<List<ParkingLotDto>> =
        runCatching { api.ownerMyLots() }

    suspend fun ownerStats(lotId: Int): Result<LotStatsDto> =
        runCatching { api.ownerLotStats(lotId) }

    suspend fun ownerHistory(lotId: Int): Result<List<ReservationDto>> =
        runCatching { api.ownerLotHistory(lotId) }
}
