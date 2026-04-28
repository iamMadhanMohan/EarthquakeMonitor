package com.example.earthquakemonitor.data.remote.api

import com.example.earthquakemonitor.BuildConfig
import com.example.earthquakemonitor.data.remote.dto.FeatureCollectionDto
import com.example.earthquakemonitor.data.remote.dto.FeatureDto
import retrofit2.http.GET
import retrofit2.http.Query

interface UsgsApi {

    @GET(BuildConfig.USGS_FEED_HOURLY)
    suspend fun getHourlyFeed(): FeatureCollectionDto

    @GET(BuildConfig.USGS_DETAIL_BY_ID)
    suspend fun getDetailById(
        @Query("eventid") eventId: String,
        @Query("format") format: String = "geojson",
    ): FeatureDto
}
