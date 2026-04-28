package com.example.earthquakemonitor.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.earthquakemonitor.core.util.AppError
import com.example.earthquakemonitor.core.util.AppResult
import com.example.earthquakemonitor.core.util.DispatcherProvider
import com.example.earthquakemonitor.domain.usecase.GetEarthquakeDetailUseCase
import com.example.earthquakemonitor.presentation.common.BaseMviViewModel
import com.example.earthquakemonitor.presentation.navigation.AppRoutes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getEarthquakeDetail: GetEarthquakeDetailUseCase,
    private val dispatchers: DispatcherProvider,
) : BaseMviViewModel<DetailIntent, DetailUiState, DetailEffect>(DetailUiState()) {

    private val route: AppRoutes.Detail = savedStateHandle.toRoute()

    init {
        setState { copy(title = route.title) }
        loadDetail()
    }

    override fun handleIntent(intent: DetailIntent) {
        when (intent) {
            DetailIntent.Retry -> loadDetail()
        }
    }

    private fun loadDetail() {
        if (currentState().isLoading && currentState().detail != null) return
        setState { copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch(dispatchers.io) {
            when (val result = getEarthquakeDetail(route.id)) {
                is AppResult.Success -> setState {
                    copy(
                        isLoading = false,
                        detail = result.data,
                        errorMessage = null,
                    )
                }
                is AppResult.Failure -> setState {
                    copy(
                        isLoading = false,
                        errorMessage = result.error.toUserMessage(),
                    )
                }
            }
        }
    }
}

private fun AppError.toUserMessage(): String = when (this) {
    AppError.Network -> "No internet connection."
    AppError.Timeout -> "The request took too long."
    is AppError.Server -> "Server error ($code)."
    is AppError.Unknown -> "Something went wrong."
}
