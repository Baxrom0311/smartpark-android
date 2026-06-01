package com.smartpark.data

import com.smartpark.BuildConfig
import com.smartpark.data.model.ParkingSlotDto
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.sse.EventSource
import okhttp3.sse.EventSourceListener
import okhttp3.sse.EventSources

@Singleton
class SseClient @Inject constructor(
    private val okHttpClient: OkHttpClient,
    private val tokenStore: TokenStore,
    private val json: Json
) {
    /**
     * Subscribes to the SSE stream for a parking lot. Emits a [ParkingSlotDto]
     * each time the backend publishes a slot status change.
     */
    fun observeLot(lotId: Int): Flow<ParkingSlotDto> = callbackFlow {
        val token = tokenStore.currentToken()
        val builder = Request.Builder()
            .url("${BuildConfig.API_BASE_URL}api/stream/parking-lots/$lotId")
            .header("Accept", "text/event-stream")
        if (!token.isNullOrBlank()) {
            builder.header("Authorization", "Bearer $token")
        }

        val factory = EventSources.createFactory(okHttpClient)
        val listener = object : EventSourceListener() {
            override fun onEvent(
                eventSource: EventSource,
                id: String?,
                type: String?,
                data: String
            ) {
                runCatching {
                    json.decodeFromString(ParkingSlotDto.serializer(), data)
                }.onSuccess { slot -> trySend(slot) }
            }

            override fun onFailure(
                eventSource: EventSource,
                t: Throwable?,
                response: Response?
            ) {
                close(t ?: IllegalStateException("SSE connection closed"))
            }

            override fun onClosed(eventSource: EventSource) {
                close()
            }
        }

        val source = factory.newEventSource(builder.build(), listener)
        awaitClose { source.cancel() }
    }
}
