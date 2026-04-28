package com.example.earthquakemonitor.presentation.summary

import androidx.compose.runtime.Immutable
import com.example.earthquakemonitor.domain.model.EarthquakeSummary
import com.example.earthquakemonitor.presentation.common.MviEffect
import com.example.earthquakemonitor.presentation.common.MviIntent
import com.example.earthquakemonitor.presentation.common.MviState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class SummaryUiState(
    val isInitialLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val title: String = "Earthquake Monitor",
    val earthquakes: ImmutableList<EarthquakeSummary> = persistentListOf(),
    val errorMessage: String? = null,
    val lastUpdatedMillis: Long? = null,
) : MviState {
    val showEmptyState: Boolean
        get() = !isInitialLoading && earthquakes.isEmpty() && errorMessage == null
}

sealed interface SummaryIntent : MviIntent {
    data object LoadInitial : SummaryIntent
    data object Refresh : SummaryIntent
    data object DismissError : SummaryIntent
    data class OpenDetail(val summary: EarthquakeSummary) : SummaryIntent
}

sealed interface SummaryEffect : MviEffect {
    data class NavigateToDetail(val id: String, val title: String) : SummaryEffect
    data class ShowError(val message: String) : SummaryEffect
}
