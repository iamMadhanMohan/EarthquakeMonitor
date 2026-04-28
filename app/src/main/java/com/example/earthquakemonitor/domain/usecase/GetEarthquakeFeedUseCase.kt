package com.example.earthquakemonitor.domain.usecase

import com.example.earthquakemonitor.core.util.AppResult
import com.example.earthquakemonitor.domain.model.EarthquakeFeed
import com.example.earthquakemonitor.domain.repository.EarthquakeRepository
import javax.inject.Inject

class GetEarthquakeFeedUseCase @Inject constructor(
    private val repository: EarthquakeRepository,
) {
    suspend operator fun invoke(): AppResult<EarthquakeFeed> = repository.getHourlyFeed()
}
