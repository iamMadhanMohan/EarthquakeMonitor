package com.example.earthquakemonitor.presentation.summary

import app.cash.turbine.test
import com.example.earthquakemonitor.core.util.AppError
import com.example.earthquakemonitor.core.util.AppResult
import com.example.earthquakemonitor.core.util.DispatcherProvider
import com.example.earthquakemonitor.domain.model.EarthquakeFeed
import com.example.earthquakemonitor.domain.model.EarthquakeSummary
import com.example.earthquakemonitor.domain.usecase.GetEarthquakeFeedUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SummaryViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private val useCase: GetEarthquakeFeedUseCase = mockk()
    private val testDispatchers = object : DispatcherProvider {
        override val io: CoroutineDispatcher = dispatcher
        override val default: CoroutineDispatcher = dispatcher
        override val main: CoroutineDispatcher = dispatcher
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loads feed on init and exposes earthquakes`() = runTest {
        coEvery { useCase() } returns AppResult.Success(
            EarthquakeFeed(
                title = "Past Hour",
                generatedAtEpochMillis = 1L,
                earthquakes = listOf(sample("a"), sample("b")),
            )
        )

        val vm = SummaryViewModel(useCase, testDispatchers)
        advanceUntilIdle()

        val state = vm.state.value
        assertEquals("Past Hour", state.title)
        assertEquals(2, state.earthquakes.size)
        assertFalse(state.isInitialLoading)
        assertNull(state.errorMessage)
        assertNotNull(state.lastUpdatedMillis)
    }

    @Test
    fun `failure surfaces error message when list is empty`() = runTest {
        coEvery { useCase() } returns AppResult.Failure(AppError.Network)

        val vm = SummaryViewModel(useCase, testDispatchers)
        advanceUntilIdle()

        assertNotNull(vm.state.value.errorMessage)
        assertFalse(vm.state.value.isInitialLoading)
    }

    @Test
    fun `OpenDetail intent emits navigation effect with id`() = runTest {
        coEvery { useCase() } returns AppResult.Success(
            EarthquakeFeed("t", 0L, listOf(sample("a")))
        )
        val vm = SummaryViewModel(useCase, testDispatchers)
        advanceUntilIdle()

        vm.effects.test {
            vm.onIntent(SummaryIntent.OpenDetail(sample("a")))
            val effect = awaitItem()
            assert(effect is SummaryEffect.NavigateToDetail)
            assertEquals("a", (effect as SummaryEffect.NavigateToDetail).id)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun sample(id: String) = EarthquakeSummary(
        id = id,
        magnitude = 4.0,
        place = "Place $id",
        timeEpochMillis = 1L,
        latitude = 1.0,
        longitude = 2.0,
        depthKm = 3.0,
        title = "M 4.0 - Place $id",
    )
}
