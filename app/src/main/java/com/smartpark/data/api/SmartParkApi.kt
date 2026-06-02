package com.smartpark.data.api

import com.smartpark.data.model.AssignOwnerRequest
import com.smartpark.data.model.CreateLotRequest
import com.smartpark.data.model.CreateReservationRequest
import com.smartpark.data.model.CreateSlotRequest
import com.smartpark.data.model.LoginRequest
import com.smartpark.data.model.LotStatsDto
import com.smartpark.data.model.ParkingLotDto
import com.smartpark.data.model.ParkingSlotDto
import com.smartpark.data.model.RateUpdateRequest
import com.smartpark.data.model.RegisterRequest
import com.smartpark.data.model.ReservationDto
import com.smartpark.data.model.RoleUpdateRequest
import com.smartpark.data.model.TokenResponse
import com.smartpark.data.model.UserDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface SmartParkApi {

    // Auth
    @POST("api/auth/register")
    suspend fun register(@Body body: RegisterRequest): UserDto

    @POST("api/auth/login")
    suspend fun login(@Body body: LoginRequest): TokenResponse

    @GET("api/auth/me")
    suspend fun me(): UserDto

    // Public / client
    @GET("api/parking-lots")
    suspend fun getParkingLots(): List<ParkingLotDto>

    @GET("api/parking-lots/{id}")
    suspend fun getLot(@Path("id") lotId: Int): ParkingLotDto

    @GET("api/parking-lots/{id}/slots")
    suspend fun getSlots(@Path("id") lotId: Int): List<ParkingSlotDto>

    @POST("api/reservations")
    suspend fun createReservation(@Body body: CreateReservationRequest): ReservationDto

    @PUT("api/reservations/{id}/end")
    suspend fun endReservation(@Path("id") id: Int): ReservationDto

    @GET("api/reservations/my")
    suspend fun myReservations(): List<ReservationDto>

    @GET("api/reservations/{id}")
    suspend fun reservationDetail(@Path("id") id: Int): ReservationDto

    // Owner
    @GET("api/owner/my-lots")
    suspend fun ownerMyLots(): List<ParkingLotDto>

    @GET("api/owner/my-lots/{id}/stats")
    suspend fun ownerLotStats(@Path("id") id: Int): LotStatsDto

    @GET("api/owner/my-lots/{id}/history")
    suspend fun ownerLotHistory(@Path("id") id: Int): List<ReservationDto>

    @PUT("api/owner/slots/{id}/rate")
    suspend fun ownerUpdateRate(
        @Path("id") slotId: Int,
        @Body body: RateUpdateRequest
    ): ParkingLotDto

    // Admin
    @POST("api/admin/parking-lots")
    suspend fun adminCreateLot(@Body body: CreateLotRequest): ParkingLotDto

    @GET("api/admin/parking-lots")
    suspend fun adminListLots(): List<ParkingLotDto>

    @PUT("api/admin/parking-lots/{id}")
    suspend fun adminUpdateLot(
        @Path("id") id: Int,
        @Body body: CreateLotRequest
    ): ParkingLotDto

    @DELETE("api/admin/parking-lots/{id}")
    suspend fun adminDeleteLot(@Path("id") id: Int)

    @POST("api/admin/parking-lots/{id}/slots")
    suspend fun adminCreateSlot(
        @Path("id") lotId: Int,
        @Body body: CreateSlotRequest
    ): ParkingSlotDto

    @POST("api/admin/parking-lots/{id}/assign-owner")
    suspend fun adminAssignOwner(
        @Path("id") lotId: Int,
        @Body body: AssignOwnerRequest
    ): ParkingLotDto

    @PUT("api/admin/users/{id}/role")
    suspend fun adminUpdateRole(
        @Path("id") userId: Int,
        @Body body: RoleUpdateRequest
    ): UserDto
}
