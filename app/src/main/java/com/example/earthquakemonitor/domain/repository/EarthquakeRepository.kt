package com.example.earthquakemonitor.domain.repository

import com.example.earthquakemonitor.core.util.AppResult
import com.example.earthquakemonitor.domain.model.EarthquakeDetail
import com.example.earthquakemonitor.domain.model.EarthquakeFeed

interface EarthquakeRepository {
    suspend fun getHourlyFeed(): AppResult<EarthquakeFeed>
    suspend fun getDetail(id: String): AppResult<EarthquakeDetail>
}
