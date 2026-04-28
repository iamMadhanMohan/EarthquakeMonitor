package com.example.earthquakemonitor.data.remote.dto

import com.google.gson.annotations.SerializedName

data class FeatureDto(
    @SerializedName("type") val type: String? = null,
    @SerializedName("id") val id: String? = null,
    @SerializedName("properties") val properties: PropertiesDto = PropertiesDto(),
    @SerializedName("geometry") val geometry: GeometryDto = GeometryDto(),
)
