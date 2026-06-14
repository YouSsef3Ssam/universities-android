package com.dge.universities.task.feature.universitiesList.data.remote.source

import com.dge.universities.task.feature.universitiesList.data.remote.api.UniversityService
import com.dge.universities.task.feature.universitiesList.data.remote.dto.UniversityResponseDto
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class RemoteUniversitiesSourceTest {
    private val universityService: UniversityService = mockk()
    private lateinit var universitiesSource: RemoteUniversitiesSource

    @BeforeEach
    fun setUp() {
        universitiesSource = RemoteUniversitiesSource(universityService)
    }

    @Test
    fun `getUniversities should return list of universities from service`() =
        runTest {
            val country = "United Arab Emirates"
            val expectedUniversities =
                listOf(
                    UniversityResponseDto(name = "University 1", country = country),
                    UniversityResponseDto(name = "University 2", country = country),
                )
            coEvery { universityService.getUniversitiesByCountry(country) } returns expectedUniversities

            val result = universitiesSource.getUniversities(country)
            assertThat(result).isEqualTo(expectedUniversities)
        }

    @Test
    fun `getUniversities should throw exception when service fails`() =
        runTest {
            val country = "United Arab Emirates"
            val exception = RuntimeException("Network error")
            coEvery { universityService.getUniversitiesByCountry(country) } throws exception

            val result =
                runCatching {
                    universitiesSource.getUniversities(country)
                }
            assertThat(result.isFailure).isTrue()
            assertThat(result.exceptionOrNull()).isEqualTo(exception)
        }
}
