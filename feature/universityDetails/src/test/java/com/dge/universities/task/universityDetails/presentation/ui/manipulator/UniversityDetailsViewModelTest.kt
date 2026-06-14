package com.dge.universities.task.universityDetails.presentation.ui.manipulator

import app.cash.turbine.test
import com.dge.universities.task.core.common.events.UniversityEvent
import com.dge.universities.task.core.common.events.UniversityEventStream
import com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator.UniversityDetailsActions
import com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator.UniversityDetailsEvents
import com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator.UniversityDetailsViewModel
import com.google.common.truth.Truth.assertThat
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UniversityDetailsViewModelTest {
    private val eventStream: UniversityEventStream = mockk(relaxed = true)
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: UniversityDetailsViewModel

    @BeforeEach
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = UniversityDetailsViewModel(eventStream)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `RefreshButtonClicked event should fire refresh event and close screen`() =
        runTest {
            viewModel.actions.test {
                viewModel.onEvent(UniversityDetailsEvents.RefreshButtonClicked)

                assertThat(awaitItem()).isEqualTo(UniversityDetailsActions.CloseScreen)
                coVerify { eventStream.fire(UniversityEvent.RefreshUniversities) }
            }
        }

    @Test
    fun `BackButtonClicked event should close screen`() =
        runTest {
            viewModel.actions.test {
                viewModel.onEvent(UniversityDetailsEvents.BackButtonClicked)
                assertThat(awaitItem()).isEqualTo(UniversityDetailsActions.CloseScreen)
            }
        }

    @Test
    fun `MissingUniversityData event should close screen`() =
        runTest {
            viewModel.actions.test {
                viewModel.onEvent(UniversityDetailsEvents.MissingUniversityData)
                assertThat(awaitItem()).isEqualTo(UniversityDetailsActions.CloseScreen)
            }
        }
}
