package com.example.earthquakemonitor.data.remote.dto

import com.google.gson.annotations.SerializedName

data class GeometryDto(
    @SerializedName("type") val type: String? = null,
    @SerializedName("coordinates") val coordinates: List<Double> = emptyList(),
)
