package com.example.earthquakemonitor.presentation.detail

import androidx.compose.runtime.Immutable
import com.example.earthquakemonitor.domain.model.EarthquakeDetail
import com.example.earthquakemonitor.presentation.common.MviEffect
import com.example.earthquakemonitor.presentation.common.MviIntent
import com.example.earthquakemonitor.presentation.common.MviState

@Immutable
data class DetailUiState(
    val isLoading: Boolean = true,
    val title: String = "",
    val detail: EarthquakeDetail? = null,
    val errorMessage: String? = null,
) : MviState

sealed interface DetailIntent : MviIntent {
    data object Retry : DetailIntent
}

sealed interface DetailEffect : MviEffect
