package com.smartpark.ui.client

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartpark.R
import com.smartpark.data.model.ReservationDto
import java.time.Instant
import java.time.format.DateTimeParseException
import kotlin.math.max

@Composable
fun ReservationDetailScreen(
    onBack: () -> Unit,
    viewModel: ReservationDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.error) {
        state.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.consumeError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bron") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                state.loading && state.reservation == null -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
                state.reservation != null -> ReservationBody(
                    reservation = state.reservation!!,
                    nowMillis = state.tickMillis,
                    ending = state.ending,
                    onEnd = viewModel::endReservation
                )
            }
        }
    }

    state.finalCost?.let { cost ->
        AlertDialog(
            onDismissRequest = {
                viewModel.consumeFinalCost()
                onBack()
            },
            title = { Text("Bron tugatildi") },
            text = { Text("Jami narx: $cost so'm") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.consumeFinalCost()
                    onBack()
                }) { Text("OK") }
            }
        )
    }
}

@Composable
private fun ReservationBody(
    reservation: ReservationDto,
    nowMillis: Long,
    ending: Boolean,
    onEnd: () -> Unit
) {
    val elapsed = remember(nowMillis, reservation.startTime, reservation.endTime) {
        formatElapsed(reservation.startTime, reservation.endTime, nowMillis)
    }
    val isActive = reservation.status == "active"
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            reservation.lotName ?: "Slot #${reservation.slotNumber ?: reservation.slotId}",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Holat: ${reservation.status}",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(24.dp))
        Text("O'tgan vaqt", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(4.dp))
        Text(elapsed, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        reservation.hourlyRate?.let { rate ->
            Text("Soatlik narx: $rate so'm", style = MaterialTheme.typography.bodyMedium)
        }
        Text(
            "Joriy narx: ${reservation.totalCost} so'm",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(32.dp))
        if (isActive) {
            Button(
                onClick = onEnd,
                enabled = !ending,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (ending) {
                    CircularProgressIndicator(
                        strokeWidth = 2.dp,
                        modifier = Modifier.height(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text(stringResource(R.string.end_reservation))
                }
            }
        }
    }
}

private fun formatElapsed(startIso: String, endIso: String?, nowMillis: Long): String {
    val startMs = parseInstantMillis(startIso) ?: return "—"
    val endMs = endIso?.let(::parseInstantMillis) ?: nowMillis
    val totalSec = max(0L, (endMs - startMs) / 1000)
    val h = totalSec / 3600
    val m = (totalSec % 3600) / 60
    val s = totalSec % 60
    return "%02d:%02d:%02d".format(h, m, s)
}

private fun parseInstantMillis(iso: String): Long? = try {
    // Backend may return "2024-01-01T12:00:00" (no offset) — append Z if missing.
    val normalized = if (iso.endsWith("Z") || iso.contains("+") || iso.matches(Regex(".*-\\d{2}:\\d{2}$"))) {
        iso
    } else {
        "${iso}Z"
    }
    Instant.parse(normalized).toEpochMilli()
} catch (_: DateTimeParseException) {
    null
}
