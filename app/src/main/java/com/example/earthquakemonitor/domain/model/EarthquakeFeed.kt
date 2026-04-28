package com.example.earthquakemonitor.domain.model

data class EarthquakeFeed(
    val title: String,
    val generatedAtEpochMillis: Long,
    val earthquakes: List<EarthquakeSummary>,
)
