package com.dge.universities.task.feature.universitiesList.domain.usecase

import com.dge.universities.task.feature.universitiesList.domain.repository.UniversitiesRepository
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
internal class RefreshUniversitiesUseCaseTest {
    private val repository: UniversitiesRepository = mockk()
    private lateinit var useCase: RefreshUniversitiesUseCase
    private val testDispatcher = StandardTestDispatcher()

    @BeforeEach
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        useCase = RefreshUniversitiesUseCase(repository, testDispatcher)
    }

    @Test
    fun `invoke should call refreshUniversities on repository`() =
        runTest {
            coEvery { repository.refreshUniversities() } returns Unit

            useCase()
            coVerify { repository.refreshUniversities() }
        }

    @Test
    fun `invoke should throw exception when repository fails`() =
        runTest {
            val exception = RuntimeException("Repository error")
            coEvery { repository.refreshUniversities() } throws exception

            val result = runCatching { useCase() }
            assertThat(result.isFailure).isTrue()
            assertThat(result.exceptionOrNull()).isInstanceOf(RuntimeException::class.java)
            assertThat(result.exceptionOrNull()).hasMessageThat().isEqualTo("Repository error")
            coVerify { repository.refreshUniversities() }
        }
}
