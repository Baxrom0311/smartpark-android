package com.smartpark.ui.client

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartpark.R
import com.smartpark.data.model.ParkingSlotDto
import com.smartpark.ui.theme.SlotFree
import com.smartpark.ui.theme.SlotOccupied
import com.smartpark.ui.theme.SlotReserved

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LotDetailScreen(
    onBack: () -> Unit,
    onReserved: (Int) -> Unit,
    viewModel: LotDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var pendingSlot by remember { mutableStateOf<ParkingSlotDto?>(null) }

    LaunchedEffect(state.error) {
        state.error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.consumeError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.lotName.ifBlank { "Parkovka #${state.lotId}" }) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = state.loading && state.slots.isNotEmpty(),
            onRefresh = { viewModel.load() },
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (state.loading && state.slots.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.slots, key = { it.id }) { slot ->
                        SlotCell(
                            slot = slot,
                            onClick = {
                                if (slot.status == "free") pendingSlot = slot
                            }
                        )
                    }
                }
            }
        }
    }

    pendingSlot?.let { slot ->
        AlertDialog(
            onDismissRequest = { pendingSlot = null },
            title = { Text("Slot #${slot.slotNumber}") },
            text = { Text("Bu slotni bron qilasizmi?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        val toReserve = slot
                        pendingSlot = null
                        viewModel.reserve(toReserve.id) { reservation ->
                            onReserved(reservation.id)
                        }
                    },
                    enabled = !state.reserving
                ) { Text(stringResource(R.string.confirm)) }
            },
            dismissButton = {
                TextButton(onClick = { pendingSlot = null }) {
                    Text(stringResource(R.string.cancel))
                }
            }
        )
    }
}

@Composable
private fun SlotCell(slot: ParkingSlotDto, onClick: () -> Unit) {
    val color: Color = when (slot.status) {
        "free" -> SlotFree
        "occupied" -> SlotOccupied
        "reserved" -> SlotReserved
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val statusLabel = when (slot.status) {
        "free" -> "Bo'sh"
        "occupied" -> "Band"
        "reserved" -> "Bron"
        else -> slot.status
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .background(color, RoundedCornerShape(12.dp))
            .clickable(enabled = slot.status == "free", onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "#${slot.slotNumber}",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                statusLabel,
                color = Color.White.copy(alpha = 0.85f),
                style = MaterialTheme.typography.labelSmall
            )
            slot.lastDistanceCm?.let { dist ->
                Text(
                    "${"%.1f".format(dist)} cm",
                    color = Color.White.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
