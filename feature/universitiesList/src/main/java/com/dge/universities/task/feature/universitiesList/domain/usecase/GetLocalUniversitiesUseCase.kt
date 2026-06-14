package com.dge.universities.task.feature.universitiesList.domain.usecase

import com.dge.universities.task.core.common.IoDispatcher
import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity
import com.dge.universities.task.feature.universitiesList.domain.repository.UniversitiesRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class GetLocalUniversitiesUseCase
    @Inject
    constructor(
        private val repository: UniversitiesRepository,
        @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    ) {
        operator fun invoke(): Flow<List<DomainUniversity>> =
            repository
                .getUniversities()
                .map { list -> list.sortedBy { it.name } }
                .flowOn(ioDispatcher)
    }
