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

/**
 * Owner stats payload returned by `GET /api/owner/my-lots/{id}/stats`.
 *
 * Backend shape (see backend/app/routers/owner.py::lot_stats):
 *  - lot_id, name, hourly_rate
 *  - total_slots, free_slots, occupied_slots, reserved_slots
 *  - today_revenue, total_revenue, completed_reservations
 *
 * All numeric fields default to 0 to keep the client forward-compatible.
 */
@Serializable
data class LotStatsDto(
    @SerialName("lot_id") val lotId: Int,
    val name: String = "",
    @SerialName("hourly_rate") val hourlyRate: Int = 0,
    @SerialName("total_slots") val totalSlots: Int = 0,
    @SerialName("free_slots") val freeSlots: Int = 0,
    @SerialName("occupied_slots") val occupiedSlots: Int = 0,
    @SerialName("reserved_slots") val reservedSlots: Int = 0,
    @SerialName("today_revenue") val todayRevenue: Int = 0,
    @SerialName("total_revenue") val totalRevenue: Int = 0,
    @SerialName("completed_reservations") val completedReservations: Int = 0
)
