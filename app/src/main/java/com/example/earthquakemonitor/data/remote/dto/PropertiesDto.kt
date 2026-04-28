package com.example.earthquakemonitor.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PropertiesDto(
    @SerializedName("mag") val mag: Double? = null,
    @SerializedName("place") val place: String? = null,
    @SerializedName("time") val time: Long? = null,
    @SerializedName("updated") val updated: Long? = null,
    @SerializedName("detail") val detail: String? = null,
    @SerializedName("url") val url: String? = null,
    @SerializedName("title") val title: String? = null,
)
