package com.smartpark.data

import com.smartpark.data.api.SmartParkApi
import com.smartpark.data.model.ApiError
import com.smartpark.data.model.CreateReservationRequest
import com.smartpark.data.model.LotStatsDto
import com.smartpark.data.model.ParkingLotDto
import com.smartpark.data.model.ParkingSlotDto
import com.smartpark.data.model.ReservationDto
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.serialization.json.Json
import retrofit2.HttpException

@Singleton
class ParkingRepository @Inject constructor(
    private val api: SmartParkApi,
    private val json: Json
) {
    suspend fun listLots(): Result<List<ParkingLotDto>> =
        runCatching { api.getParkingLots() }

    suspend fun getLot(lotId: Int): Result<ParkingLotDto> =
        runCatching { api.getLot(lotId) }

    suspend fun listSlots(lotId: Int): Result<List<ParkingSlotDto>> =
        runCatching { api.getSlots(lotId) }

    suspend fun reserve(slotId: Int): Result<ReservationDto> =
        runCatching {
            api.createReservation(CreateReservationRequest(slotId))
        }.recoverCatching { throw mapError(it) }

    suspend fun endReservation(id: Int): Result<ReservationDto> =
        runCatching {
            api.endReservation(id)
        }.recoverCatching { throw mapError(it) }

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

    private fun mapError(t: Throwable): Throwable {
        if (t is HttpException) {
            val raw = t.response()?.errorBody()?.string().orEmpty()
            val detail = runCatching {
                json.decodeFromString(ApiError.serializer(), raw).detail
            }.getOrNull()
            val msg = when (t.code()) {
                409 -> when {
                    detail?.contains("active reservation") == true ->
                        "Sizda allaqachon aktiv bron bor. Avval uni tugating."
                    detail?.contains("not free") == true ->
                        "Bu joy hozir band. Boshqa joyni tanlang."
                    else -> detail ?: "Bu amalni bajarib bo'lmadi"
                }
                404 -> detail ?: "Topilmadi"
                403 -> detail ?: "Ruxsat yo'q"
                else -> detail ?: "Server xatosi (${t.code()})"
            }
            return IllegalStateException(msg)
        }
        return t
    }
}
