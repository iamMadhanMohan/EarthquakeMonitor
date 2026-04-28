package com.example.earthquakemonitor.presentation.detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.earthquakemonitor.domain.model.EarthquakeDetail
import com.example.earthquakemonitor.presentation.common.Formatters

@Composable
fun DetailInfoSection(
    detail: EarthquakeDetail,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        MagnitudeHeader(detail = detail)
        InfoRow(label = "Magnitude", value = Formatters.formatMagnitude(detail.magnitude))
        InfoRow(label = "Date & time", value = Formatters.formatDateTime(detail.timeEpochMillis))
        InfoRow(label = "Location", value = detail.place ?: "Unknown")
        InfoRow(
            label = "Coordinates",
            value = Formatters.formatLatLng(detail.latitude, detail.longitude),
        )
        InfoRow(label = "Depth", value = Formatters.formatDepth(detail.depthKm))
    }
}
