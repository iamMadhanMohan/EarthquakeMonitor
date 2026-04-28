package com.example.earthquakemonitor.presentation.summary

import androidx.lifecycle.viewModelScope
import com.example.earthquakemonitor.core.util.AppError
import com.example.earthquakemonitor.core.util.AppResult
import com.example.earthquakemonitor.core.util.DispatcherProvider
import com.example.earthquakemonitor.domain.usecase.GetEarthquakeFeedUseCase
import com.example.earthquakemonitor.presentation.common.BaseMviViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SummaryViewModel @Inject constructor(
    private val getEarthquakeFeed: GetEarthquakeFeedUseCase,
    private val dispatchers: DispatcherProvider,
) : BaseMviViewModel<SummaryIntent, SummaryUiState, SummaryEffect>(SummaryUiState()) {

    init {
        onIntent(SummaryIntent.LoadInitial)
    }

    override fun handleIntent(intent: SummaryIntent) {
        when (intent) {
            SummaryIntent.LoadInitial -> loadFeed(isRefresh = false)
            SummaryIntent.Refresh -> loadFeed(isRefresh = true)
            SummaryIntent.DismissError -> setState { copy(errorMessage = null) }
            is SummaryIntent.OpenDetail -> sendEffect(
                SummaryEffect.NavigateToDetail(
                    id = intent.summary.id,
                    title = intent.summary.title,
                )
            )
        }
    }

    private fun loadFeed(isRefresh: Boolean) {
        if (currentState().isInitialLoading || currentState().isRefreshing) return
        setState {
            copy(
                isInitialLoading = !isRefresh && earthquakes.isEmpty(),
                isRefreshing = isRefresh,
                errorMessage = null,
            )
        }
        viewModelScope.launch(dispatchers.io) {
            when (val result = getEarthquakeFeed()) {
                is AppResult.Success -> setState {
                    copy(
                        isInitialLoading = false,
                        isRefreshing = false,
                        title = result.data.title,
                        earthquakes = result.data.earthquakes.toImmutableList(),
                        lastUpdatedMillis = System.currentTimeMillis(),
                        errorMessage = null,
                    )
                }
                is AppResult.Failure -> {
                    val message = result.error.toUserMessage()
                    setState {
                        copy(
                            isInitialLoading = false,
                            isRefreshing = false,
                            errorMessage = if (earthquakes.isEmpty()) message else null,
                        )
                    }
                    if (currentState().earthquakes.isNotEmpty()) {
                        sendEffect(SummaryEffect.ShowError(message))
                    }
                }
            }
        }
    }
}

private fun AppError.toUserMessage(): String = when (this) {
    AppError.Network -> "No internet connection. Pull down to retry."
    AppError.Timeout -> "The request took too long. Please try again."
    is AppError.Server -> "Server error ($code). Please try again shortly."
    is AppError.Unknown -> "Something went wrong. Please try again."
}
