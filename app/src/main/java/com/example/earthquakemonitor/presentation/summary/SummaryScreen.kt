package com.example.earthquakemonitor.presentation.summary

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.earthquakemonitor.presentation.common.components.CenteredLoading
import com.example.earthquakemonitor.presentation.common.components.CenteredMessage
import com.example.earthquakemonitor.presentation.summary.components.EarthquakeList
import com.example.earthquakemonitor.presentation.summary.components.RefreshHintBanner
import com.example.earthquakemonitor.presentation.summary.components.SummaryTopBar
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SummaryRoute(
    onOpenDetail: (id: String, title: String) -> Unit,
    viewModel: SummaryViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    EffectsListener(
        effects = viewModel.effects,
        snackbarHostState = snackbarHostState,
        onOpenDetail = onOpenDetail,
    )

    SummaryScreen(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = viewModel::onIntent,
    )
}

@Composable
private fun EffectsListener(
    effects: Flow<SummaryEffect>,
    snackbarHostState: SnackbarHostState,
    onOpenDetail: (String, String) -> Unit,
) {
    LaunchedEffect(Unit) {
        effects.collectLatest { effect ->
            when (effect) {
                is SummaryEffect.NavigateToDetail -> onOpenDetail(effect.id, effect.title)
                is SummaryEffect.ShowError -> snackbarHostState.showSnackbar(effect.message)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SummaryScreen(
    state: SummaryUiState,
    snackbarHostState: SnackbarHostState,
    onIntent: (SummaryIntent) -> Unit,
) {
    Scaffold(
        topBar = {
            SummaryTopBar(
                title = state.title,
                refreshEnabled = !state.isRefreshing && !state.isInitialLoading,
                onRefresh = { onIntent(SummaryIntent.Refresh) },
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            RefreshHintBanner(
                isRefreshing = state.isRefreshing,
                lastUpdatedMillis = state.lastUpdatedMillis,
            )
            PullToRefreshBox(
                isRefreshing = state.isRefreshing,
                onRefresh = { onIntent(SummaryIntent.Refresh) },
                modifier = Modifier.fillMaxSize(),
            ) {
                SummaryBody(state = state, onIntent = onIntent)
            }
        }
    }
}

@Composable
private fun SummaryBody(
    state: SummaryUiState,
    onIntent: (SummaryIntent) -> Unit,
) {
    when {
        state.isInitialLoading -> CenteredLoading()
        state.errorMessage != null && state.earthquakes.isEmpty() ->
            CenteredMessage(
                title = "Unable to load earthquakes",
                body = state.errorMessage,
            )
        state.showEmptyState -> CenteredMessage(
            title = "All quiet",
            body = "No earthquakes reported in the last hour. Pull down to check again.",
        )
        else -> EarthquakeList(
            earthquakes = state.earthquakes,
            onClick = { onIntent(SummaryIntent.OpenDetail(it)) },
        )
    }
}
