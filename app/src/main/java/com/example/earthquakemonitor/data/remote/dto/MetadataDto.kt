package com.example.earthquakemonitor.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MetadataDto(
    @SerializedName("title") val title: String? = null,
    @SerializedName("generated") val generated: Long? = null,
    @SerializedName("count") val count: Int? = null,
)
