package com.smartpark.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Public lot representation returned by `GET /api/parking-lots`.
 * Backed by the `LotPublicOut` Pydantic schema on the server, which
 * always provides total/free/occupied/reserved slot counts.
 */
@Serializable
data class ParkingLotDto(
    val id: Int,
    val name: String,
    val address: String? = null,
    @SerialName("hourly_rate") val hourlyRate: Int,
    @SerialName("owner_id") val ownerId: Int? = null,
    @SerialName("is_active") val isActive: Boolean = true,
    @SerialName("total_slots") val totalSlots: Int = 0,
    @SerialName("free_slots") val freeSlots: Int = 0,
    @SerialName("occupied_slots") val occupiedSlots: Int = 0,
    @SerialName("reserved_slots") val reservedSlots: Int = 0
)

@Serializable
data class ParkingSlotDto(
    val id: Int,
    @SerialName("lot_id") val lotId: Int,
    @SerialName("slot_number") val slotNumber: Int,
    @SerialName("sensor_id") val sensorId: String? = null,
    val status: String,
    @SerialName("is_active") val isActive: Boolean = true,
    @SerialName("last_distance_cm") val lastDistanceCm: Float? = null
)

@Serializable
data class CreateLotRequest(
    val name: String,
    val address: String? = null,
    @SerialName("hourly_rate") val hourlyRate: Int = 5000
)

@Serializable
data class CreateSlotRequest(
    @SerialName("slot_number") val slotNumber: Int,
    @SerialName("sensor_id") val sensorId: String? = null
)

@Serializable
data class AssignOwnerRequest(
    @SerialName("owner_id") val ownerId: Int
)

@Serializable
data class RoleUpdateRequest(
    val role: String
)

@Serializable
data class RateUpdateRequest(
    @SerialName("hourly_rate") val hourlyRate: Int
)
