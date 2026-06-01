package com.smartpark.ui.client

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Placeholder for the client lots-list screen. Real implementation lands in Task 16
 * (LazyColumn of lot cards + free count + navigation to lot detail with SSE).
 */
@Composable
fun LotsListScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Parkovkalar") }) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Parkovkalar ro'yxati keyingi yangilanishda",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
