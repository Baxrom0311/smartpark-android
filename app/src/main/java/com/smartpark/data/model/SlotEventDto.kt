package com.smartpark.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Slot update event broadcast over SSE by the backend
 * (see backend/app/services/device_service.py + routers/stream.py).
 *
 * Note: the backend uses `slot_id` (not `id`) to identify the slot,
 * so this DTO is intentionally separate from [ParkingSlotDto].
 */
@Serializable
data class SlotEventDto(
    val type: String = "slot_update",
    @SerialName("lot_id") val lotId: Int = 0,
    @SerialName("slot_id") val slotId: Int,
    @SerialName("slot_number") val slotNumber: Int,
    val status: String,
    @SerialName("distance_cm") val distanceCm: Float? = null
)
