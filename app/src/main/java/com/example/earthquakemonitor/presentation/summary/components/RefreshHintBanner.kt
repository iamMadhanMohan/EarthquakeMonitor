package com.example.earthquakemonitor.presentation.summary.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.earthquakemonitor.presentation.common.Formatters

@Composable
fun RefreshHintBanner(
    isRefreshing: Boolean,
    lastUpdatedMillis: Long?,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = modifier.fillMaxWidth(),
    ) {
        val message = when {
            isRefreshing -> "Fetching latest earthquakes…"
            lastUpdatedMillis != null ->
                "Updated ${Formatters.formatRelative(lastUpdatedMillis)} • Pull down to refresh"
            else -> "Pull down to get the latest updates"
        }
        Text(
            text = message,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp, horizontal = 16.dp),
        )
    }
}
