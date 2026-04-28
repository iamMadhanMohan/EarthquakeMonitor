package com.example.earthquakemonitor.data.mapper

import com.example.earthquakemonitor.data.remote.dto.FeatureCollectionDto
import com.example.earthquakemonitor.data.remote.dto.FeatureDto
import com.example.earthquakemonitor.data.remote.dto.GeometryDto
import com.example.earthquakemonitor.domain.model.EarthquakeDetail
import com.example.earthquakemonitor.domain.model.EarthquakeFeed
import com.example.earthquakemonitor.domain.model.EarthquakeSummary

object EarthquakeMapper {

    private const val FALLBACK_TITLE = "Earthquakes"

    fun toFeed(dto: FeatureCollectionDto): EarthquakeFeed = EarthquakeFeed(
        title = dto.metadata.title ?: FALLBACK_TITLE,
        generatedAtEpochMillis = dto.metadata.generated ?: 0L,
        earthquakes = dto.features.mapNotNull { it.toSummaryOrNull() },
    )

    fun toDetail(dto: FeatureDto): EarthquakeDetail? {
        val id = dto.id ?: return null
        val (lng, lat, depth) = dto.geometry.coordinatesOrNull() ?: return null
        val props = dto.properties
        return EarthquakeDetail(
            id = id,
            magnitude = props.mag,
            place = props.place,
            timeEpochMillis = props.time ?: 0L,
            latitude = lat,
            longitude = lng,
            depthKm = depth,
            title = props.title ?: props.place ?: id,
        )
    }

    private fun FeatureDto.toSummaryOrNull(): EarthquakeSummary? {
        val id = id ?: return null
        val (lng, lat, depth) = geometry.coordinatesOrNull() ?: return null
        return EarthquakeSummary(
            id = id,
            magnitude = properties.mag,
            place = properties.place,
            timeEpochMillis = properties.time ?: 0L,
            latitude = lat,
            longitude = lng,
            depthKm = depth,
            title = properties.title ?: properties.place ?: id,
        )
    }

    private fun GeometryDto.coordinatesOrNull(): Triple<Double, Double, Double>? {
        if (coordinates.size < 3) return null
        return Triple(coordinates[0], coordinates[1], coordinates[2])
    }
}
