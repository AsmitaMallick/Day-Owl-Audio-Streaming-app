package com.example.dayowl.ui.debug

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.dayowl.ui.components.DayOwlTopBar
import com.example.dayowl.ui.components.ScreenTitle
import com.example.dayowl.ui.components.StatRow
import com.example.dayowl.ui.theme.Spacing

@Composable
fun DebugScreen(onNavigateBack: () -> Unit) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            DayOwlTopBar(onNavigateBack = onNavigateBack)
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(
                start = Spacing.lg,
                end = Spacing.lg,
                bottom = Spacing.xxl
            )
        ) {
            item { ScreenTitle("Debug") }

            section("Capture", listOf("Capture status", "Bytes captured"))
            section("Transport", listOf("Packets sent", "Packets received", "Dropped packets"))
            section("Buffer", listOf("Average latency", "Jitter", "Buffer fill"))
        }
    }
}


@Composable
private fun SectionHeader(title: String) {
    Column {
        Text(text = title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(Spacing.xs))
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    }
}

private fun LazyListScope.section(title: String, labels: List<String>) {
    item {
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(Spacing.xs))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
    items(labels.size) { index ->
        StatRow(label = labels[index], value = null)
    }
    item { Spacer(modifier = Modifier.height(Spacing.lg)) }
}
