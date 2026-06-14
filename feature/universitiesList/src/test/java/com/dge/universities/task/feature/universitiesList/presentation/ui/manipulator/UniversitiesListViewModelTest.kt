package com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator

import app.cash.turbine.test
import com.dge.universities.task.core.common.events.UniversityEvent
import com.dge.universities.task.core.common.events.UniversityEventStream
import com.dge.universities.task.core.navigation.args.UniversityArgs
import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity
import com.dge.universities.task.feature.universitiesList.domain.usecase.GetLocalUniversitiesUseCase
import com.dge.universities.task.feature.universitiesList.domain.usecase.RefreshUniversitiesUseCase
import com.dge.universities.task.feature.universitiesList.presentation.model.UniversityUI
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UniversitiesListViewModelTest {
    private val getLocalUniversitiesUseCase: GetLocalUniversitiesUseCase = mockk()
    private val refreshUniversitiesUseCase: RefreshUniversitiesUseCase = mockk()
    private val eventStream: UniversityEventStream = mockk()
    private val testDispatcher = StandardTestDispatcher()
    private val eventsFlow = MutableSharedFlow<UniversityEvent>()
    private lateinit var viewModel: UniversitiesListViewModel

    @BeforeEach
    fun setUp() {
        Dispatchers.setMain(testDispatcher)

        coEvery { refreshUniversitiesUseCase() } returns Unit
        every { eventStream.events } returns eventsFlow
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initialization should observe universities, map to UI, and trigger refresh`() =
        runTest {
            val domainUniversities =
                listOf(
                    DomainUniversity(
                        name = "U1",
                        country = "UAE",
                        alphaTwoCode = "AE",
                        domains = listOf("d1"),
                        stateProvince = "Dubai",
                        webPages = listOf("w1"),
                    ),
                )
            every { getLocalUniversitiesUseCase() } returns flowOf(domainUniversities)

            viewModel = UniversitiesListViewModel(getLocalUniversitiesUseCase, refreshUniversitiesUseCase, eventStream)
            advanceUntilIdle()

            viewModel.state.test {
                val state = awaitItem()

                assertThat(state.universities).isNotNull()
                assertThat(state.universities?.first()).isInstanceOf(UniversityUI::class.java)

                assertThat(state.universities?.size).isEqualTo(domainUniversities.size)
                val uiModel = state.universities!!.first()
                val domainModel = domainUniversities.first()

                assertThat(uiModel.name).isEqualTo(domainModel.name)
                assertThat(uiModel.country).isEqualTo(domainModel.country)
                assertThat(uiModel.alphaTwoCode).isEqualTo(domainModel.alphaTwoCode)
                assertThat(uiModel.domains).isEqualTo(domainModel.domains)
                assertThat(uiModel.stateProvince).isEqualTo(domainModel.stateProvince)
                assertThat(uiModel.webPages).isEqualTo(domainModel.webPages)

                cancelAndIgnoreRemainingEvents()
            }
            coVerify { refreshUniversitiesUseCase() }
        }

    @Test
    fun `Refresh event from eventStream should trigger refreshUniversities`() =
        runTest {
            every { getLocalUniversitiesUseCase() } returns flowOf(emptyList())
            viewModel = UniversitiesListViewModel(getLocalUniversitiesUseCase, refreshUniversitiesUseCase, eventStream)
            advanceUntilIdle()

            eventsFlow.emit(UniversityEvent.RefreshUniversities)
            advanceUntilIdle()

            coVerify(exactly = 2) { refreshUniversitiesUseCase() }
        }

    @Test
    fun `RetryButtonClicked event should trigger refreshUniversities`() =
        runTest {
            every { getLocalUniversitiesUseCase() } returns flowOf(emptyList())
            viewModel = UniversitiesListViewModel(getLocalUniversitiesUseCase, refreshUniversitiesUseCase, eventStream)
            advanceUntilIdle()

            viewModel.onEvent(UniversitiesListEvents.RetryButtonClicked)
            advanceUntilIdle()

            coVerify(exactly = 2) { refreshUniversitiesUseCase() }
        }

    @Test
    fun `Refresh event from eventStream should trigger refresh without showing loading`() =
        runTest {
            every { getLocalUniversitiesUseCase() } returns flowOf(emptyList())
            viewModel = UniversitiesListViewModel(getLocalUniversitiesUseCase, refreshUniversitiesUseCase, eventStream)
            advanceUntilIdle()

            viewModel.state.test {
                assertThat(awaitItem().isLoading).isFalse()
                eventsFlow.emit(UniversityEvent.RefreshUniversities)

                expectNoEvents()
                advanceUntilIdle()
                coVerify(exactly = 2) { refreshUniversitiesUseCase() }
            }
        }

    @Test
    fun `UniversityClicked event should emit NavigateToDetails action with mapped Args`() =
        runTest {
            every { getLocalUniversitiesUseCase() } returns flowOf(emptyList())
            viewModel = UniversitiesListViewModel(getLocalUniversitiesUseCase, refreshUniversitiesUseCase, eventStream)

            val universityUI =
                UniversityUI(
                    name = "U1",
                    country = "UAE",
                    alphaTwoCode = "AE",
                    domains = listOf("d1"),
                    stateProvince = "Dubai",
                    webPages = listOf("w1"),
                )

            viewModel.actions.test {
                viewModel.onEvent(UniversitiesListEvents.UniversityItemClicked(universityUI))

                val action = awaitItem()
                assertThat(action).isInstanceOf(UniversitiesListNavigationActionCallbacks.NavigateToDetails::class.java)

                val args = (action as UniversitiesListNavigationActionCallbacks.NavigateToDetails).university
                assertThat(args).isInstanceOf(UniversityArgs::class.java)

                assertThat(args.name).isEqualTo(universityUI.name)
                assertThat(args.country).isEqualTo(universityUI.country)
                assertThat(args.alphaTwoCode).isEqualTo(universityUI.alphaTwoCode)
                assertThat(args.domains).isEqualTo(universityUI.domains)
                assertThat(args.stateProvince).isEqualTo(universityUI.stateProvince)
                assertThat(args.webPages).isEqualTo(universityUI.webPages)

                cancelAndIgnoreRemainingEvents()
            }
        }
}
