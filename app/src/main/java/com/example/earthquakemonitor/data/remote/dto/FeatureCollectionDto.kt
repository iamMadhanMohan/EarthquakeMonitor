package com.example.earthquakemonitor.data.remote.dto

import com.google.gson.annotations.SerializedName

data class FeatureCollectionDto(
    @SerializedName("type") val type: String? = null,
    @SerializedName("metadata") val metadata: MetadataDto = MetadataDto(),
    @SerializedName("features") val features: List<FeatureDto> = emptyList(),
)
