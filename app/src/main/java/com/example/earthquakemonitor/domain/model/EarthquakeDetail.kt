package com.example.earthquakemonitor.domain.model

data class EarthquakeDetail(
    val id: String,
    val magnitude: Double?,
    val place: String?,
    val timeEpochMillis: Long,
    val latitude: Double,
    val longitude: Double,
    val depthKm: Double,
    val title: String,
)
