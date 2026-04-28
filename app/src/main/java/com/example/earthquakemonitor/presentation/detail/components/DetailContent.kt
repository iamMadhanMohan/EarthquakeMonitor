package com.example.earthquakemonitor.presentation.detail.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.earthquakemonitor.domain.model.EarthquakeDetail

@Composable
fun DetailContent(
    detail: EarthquakeDetail,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize()) {
        DetailInfoSection(
            detail = detail,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        EpicenterMap(
            detail = detail,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        )
    }
}
