package com.example.earthquakemonitor.presentation.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.earthquakemonitor.presentation.common.components.CenteredLoading
import com.example.earthquakemonitor.presentation.detail.components.DetailContent
import com.example.earthquakemonitor.presentation.detail.components.DetailErrorView
import com.example.earthquakemonitor.presentation.detail.components.DetailTopBar

@Composable
fun DetailRoute(
    onBack: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    DetailScreen(
        state = state,
        onBack = onBack,
        onIntent = viewModel::onIntent,
    )
}

@Composable
private fun DetailScreen(
    state: DetailUiState,
    onBack: () -> Unit,
    onIntent: (DetailIntent) -> Unit,
) {
    Scaffold(
        topBar = {
            DetailTopBar(title = state.title, onBack = onBack)
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            when {
                state.isLoading && state.detail == null -> CenteredLoading()
                state.errorMessage != null && state.detail == null -> DetailErrorView(
                    message = state.errorMessage,
                    onRetry = { onIntent(DetailIntent.Retry) },
                )
                state.detail != null -> DetailContent(detail = state.detail)
            }
        }
    }
}
