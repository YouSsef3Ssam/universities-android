package com.dge.universities.task.feature.universitiesList.domain.repository

import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity
import kotlinx.coroutines.flow.Flow

internal interface UniversitiesRepository {
    fun getUniversities(): Flow<List<DomainUniversity>>

    suspend fun refreshUniversities()
}
