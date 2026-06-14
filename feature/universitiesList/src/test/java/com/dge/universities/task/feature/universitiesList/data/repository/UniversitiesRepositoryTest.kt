package com.dge.universities.task.feature.universitiesList.data.repository

import app.cash.turbine.test
import com.dge.universities.task.feature.universitiesList.common.COUNTRY_NAME
import com.dge.universities.task.feature.universitiesList.data.local.dao.UniversitiesDao
import com.dge.universities.task.feature.universitiesList.data.local.entities.UniversityEntity
import com.dge.universities.task.feature.universitiesList.data.remote.source.UniversitiesSource
import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class UniversitiesRepositoryTest {
    private val remoteSource: UniversitiesSource = mockk()
    private val localSource: UniversitiesDao = mockk()
    private lateinit var repository: UniversitiesRepositoryImpl

    @BeforeEach
    fun setUp() {
        repository = UniversitiesRepositoryImpl(remoteSource, localSource)
    }

    @Test
    fun `getUniversities should return flow of domain universities from local source`() =
        runTest {
            val entities =
                listOf(
                    UniversityEntity(
                        id = "1",
                        name = "U1",
                        country = COUNTRY_NAME,
                        alphaTwoCode = "AE",
                        domains = listOf("d1"),
                        stateProvince = "Dubai",
                        webPages = listOf("w1"),
                    ),
                )
            every { localSource.getAllUniversities(COUNTRY_NAME) } returns flowOf(entities)

            repository.getUniversities().test {
                val result = awaitItem()

                assertThat(result.first()).isInstanceOf(DomainUniversity::class.java)

                assertThat(result.size).isEqualTo(entities.size)
                assertThat(result.first().name).isEqualTo(entities.first().name)
                assertThat(result.first().country).isEqualTo(entities.first().country)
                assertThat(result.first().alphaTwoCode).isEqualTo(entities.first().alphaTwoCode)
                assertThat(result.first().domains).isEqualTo(entities.first().domains)
                assertThat(result.first().stateProvince).isEqualTo(entities.first().stateProvince)
                assertThat(result.first().webPages).isEqualTo(entities.first().webPages)
                cancelAndIgnoreRemainingEvents()
            }
        }

    @Test
    fun `refreshUniversities should fetch from remote, and save to local`() =
        runTest {
            coEvery { remoteSource.getUniversities(COUNTRY_NAME) } returns listOf()
            coEvery { localSource.insertAll(any()) } returns Unit

            repository.refreshUniversities()

            coVerify { remoteSource.getUniversities(COUNTRY_NAME) }
            coVerify { localSource.insertAll(any()) }
        }
}
