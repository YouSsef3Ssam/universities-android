package com.dge.universities.task.feature.universitiesList.domain.usecase

import app.cash.turbine.test
import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity
import com.dge.universities.task.feature.universitiesList.domain.repository.UniversitiesRepository
import com.google.common.truth.Truth.assertThat
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetLocalUniversitiesUseCaseTest {
    private val repository: UniversitiesRepository = mockk()
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var useCase: GetLocalUniversitiesUseCase

    @BeforeEach
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        useCase = GetLocalUniversitiesUseCase(repository, testDispatcher)
    }

    @Test
    fun `invoke should return sorted universities from repository`() =
        runTest {
            val universities =
                listOf(
                    DomainUniversity(
                        name = "B",
                        country = "",
                        alphaTwoCode = "",
                        domains = emptyList(),
                        stateProvince = null,
                        webPages = emptyList(),
                    ),
                    DomainUniversity(
                        name = "A",
                        country = "",
                        alphaTwoCode = "",
                        domains = emptyList(),
                        stateProvince = null,
                        webPages = emptyList(),
                    ),
                )
            every { repository.getUniversities() } returns flowOf(universities)

            useCase().test {
                val result = awaitItem()

                assertThat(result.first()).isInstanceOf(DomainUniversity::class.java)

                assertThat(result.size).isEqualTo(universities.size)
                assertThat(result[0].name).isEqualTo(universities[1].name)
                assertThat(result[1].name).isEqualTo(universities[0].name)

                cancelAndIgnoreRemainingEvents()
            }
        }
}
