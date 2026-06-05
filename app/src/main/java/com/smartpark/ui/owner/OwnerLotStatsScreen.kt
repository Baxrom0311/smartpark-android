package com.smartpark.ui.owner

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartpark.data.model.LotStatsDto
import com.smartpark.data.model.ParkingSlotDto
import com.smartpark.data.model.ReservationDto
import com.smartpark.ui.theme.SlotFree
import com.smartpark.ui.theme.SlotOccupied
import com.smartpark.ui.theme.SlotReserved

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OwnerLotStatsScreen(
    onBack: () -> Unit,
    viewModel: OwnerLotStatsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.stats?.name ?: "Parkovka") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = state.loading && state.stats != null,
            onRefresh = { viewModel.refresh() },
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                state.loading && state.stats == null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator() }
                }
                state.stats == null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            state.error ?: "Statistika topilmadi",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
                else -> StatsContent(
                    stats = state.stats!!,
                    slots = state.slots,
                    history = state.history
                )
            }
        }
    }
}

@Composable
private fun StatsContent(
    stats: LotStatsDto,
    slots: List<ParkingSlotDto>,
    history: List<ReservationDto>
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Summary counts
        item { CountsRow(stats) }

        // Revenue card
        item { RevenueCard(stats) }

        // Slot cards header
        item {
            Text(
                "Parkovka joylari",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Individual slot cards
        items(slots, key = { "slot_${it.id}" }) { slot ->
            SlotCard(slot)
        }

        // History header
        item(key = "history_header") {
            Text(
                "Bron tarixi",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        if (history.isEmpty()) {
            item(key = "history_empty") {
                Text(
                    "Bron tarixi yo'q",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            items(history, key = { "res_${it.id}" }) { res -> HistoryRow(res) }
        }
    }
}

@Composable
private fun CountsRow(stats: LotStatsDto) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CountChip(
            label = "Jami",
            value = stats.totalSlots,
            color = MaterialTheme.colorScheme.primaryContainer,
            textColor = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.weight(1f)
        )
        CountChip(
            label = "Bo'sh",
            value = stats.freeSlots,
            color = Color(0xFF1B5E20).copy(alpha = 0.15f),
            textColor = SlotFree,
            modifier = Modifier.weight(1f)
        )
        CountChip(
            label = "Band",
            value = stats.occupiedSlots,
            color = Color(0xFFB71C1C).copy(alpha = 0.15f),
            textColor = SlotOccupied,
            modifier = Modifier.weight(1f)
        )
        CountChip(
            label = "Bron",
            value = stats.reservedSlots,
            color = Color(0xFFF57F17).copy(alpha = 0.15f),
            textColor = SlotReserved,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun CountChip(
    label: String,
    value: Int,
    color: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "$value",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = textColor.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
private fun RevenueCard(stats: LotStatsDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    "Bugungi daromad",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "${stats.todayRevenue} so'm",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    "Jami daromad",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "${stats.totalRevenue} so'm",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
private fun SlotCard(slot: ParkingSlotDto) {
    val statusColor = when (slot.status) {
        "free" -> SlotFree
        "occupied" -> SlotOccupied
        "reserved" -> SlotReserved
        else -> Color.Gray
    }
    val statusLabel = when (slot.status) {
        "free" -> "Bo'sh"
        "occupied" -> "Band"
        "reserved" -> "Bron qilingan"
        else -> slot.status
    }
    val bgColor = when (slot.status) {
        "free" -> Color(0xFF1B5E20).copy(alpha = 0.08f)
        "occupied" -> Color(0xFFB71C1C).copy(alpha = 0.08f)
        "reserved" -> Color(0xFFF57F17).copy(alpha = 0.08f)
        else -> Color.Transparent
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Slot number badge
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(statusColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "${slot.slotNumber}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            Spacer(Modifier.width(16.dp))

            // Status info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Slot #${slot.slotNumber}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    statusLabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = statusColor,
                    fontWeight = FontWeight.Medium
                )
            }

            // Distance value
            Column(horizontalAlignment = Alignment.End) {
                slot.lastDistanceCm?.let { dist ->
                    Text(
                        "${"%.1f".format(dist)} cm",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        "masofa",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } ?: Text(
                    "—",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun HistoryRow(res: ReservationDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Slot #${res.slotNumber ?: res.slotId}",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    when (res.status) {
                        "active" -> "Aktiv"
                        "completed" -> "Tugallangan"
                        "cancelled" -> "Bekor"
                        else -> res.status
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                "Boshlanish: ${res.startTime}",
                style = MaterialTheme.typography.bodySmall
            )
            res.endTime?.let {
                Text("Tugash: $it", style = MaterialTheme.typography.bodySmall)
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))
            Text(
                "${res.totalCost} so'm",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
