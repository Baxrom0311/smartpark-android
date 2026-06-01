package com.smartpark.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ReservationDto(
    val id: Int,
    @SerialName("slot_id") val slotId: Int,
    @SerialName("user_id") val userId: Int,
    @SerialName("start_time") val startTime: String,
    @SerialName("end_time") val endTime: String? = null,
    @SerialName("total_cost") val totalCost: Int = 0,
    val status: String,
    @SerialName("lot_name") val lotName: String? = null,
    @SerialName("slot_number") val slotNumber: Int? = null,
    @SerialName("hourly_rate") val hourlyRate: Int? = null
)

@Serializable
data class CreateReservationRequest(
    @SerialName("slot_id") val slotId: Int
)

@Serializable
data class LotStatsDto(
    @SerialName("lot_id") val lotId: Int,
    @SerialName("free_count") val freeCount: Int,
    @SerialName("occupied_count") val occupiedCount: Int,
    @SerialName("reserved_count") val reservedCount: Int,
    @SerialName("today_revenue") val todayRevenue: Int,
    @SerialName("active_reservations") val activeReservations: Int
)
