package com.example.earthquakemonitor.domain.usecase

import com.example.earthquakemonitor.core.util.AppResult
import com.example.earthquakemonitor.domain.model.EarthquakeDetail
import com.example.earthquakemonitor.domain.repository.EarthquakeRepository
import javax.inject.Inject

class GetEarthquakeDetailUseCase @Inject constructor(
    private val repository: EarthquakeRepository,
) {
    suspend operator fun invoke(id: String): AppResult<EarthquakeDetail> =
        repository.getDetail(id)
}
