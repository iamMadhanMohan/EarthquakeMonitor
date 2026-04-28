package com.example.earthquakemonitor.presentation.summary.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.earthquakemonitor.domain.model.EarthquakeSummary
import kotlinx.collections.immutable.ImmutableList

@Composable
fun EarthquakeList(
    earthquakes: ImmutableList<EarthquakeSummary>,
    onClick: (EarthquakeSummary) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(items = earthquakes, key = { it.id }) { summary ->
            EarthquakeRow(summary = summary, onClick = onClick)
            EarthquakeRowDivider()
        }
    }
}
