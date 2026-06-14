package com.dge.universities.task.feature.universitiesList.data.repository

import com.dge.universities.task.feature.universitiesList.common.COUNTRY_NAME
import com.dge.universities.task.feature.universitiesList.data.local.dao.UniversitiesDao
import com.dge.universities.task.feature.universitiesList.data.mappers.toEntity
import com.dge.universities.task.feature.universitiesList.data.remote.source.UniversitiesSource
import com.dge.universities.task.feature.universitiesList.domain.mapper.toDomain
import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity
import com.dge.universities.task.feature.universitiesList.domain.repository.UniversitiesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class UniversitiesRepositoryImpl
    @Inject
    constructor(
        private val remoteSource: UniversitiesSource,
        private val localSource: UniversitiesDao,
    ) : UniversitiesRepository {
        override fun getUniversities(): Flow<List<DomainUniversity>> {
            return localSource
                .getAllUniversities(country = COUNTRY_NAME)
                .map { entities ->
                    entities.map { it.toDomain() }
                }
        }

        override suspend fun refreshUniversities() {
            val remoteUniversities = remoteSource.getUniversities(country = COUNTRY_NAME)
            localSource.insertAll(remoteUniversities.map { it.toEntity() })
        }
    }
