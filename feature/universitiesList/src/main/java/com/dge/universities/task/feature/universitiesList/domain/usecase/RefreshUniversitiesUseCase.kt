package com.dge.universities.task.feature.universitiesList.domain.usecase

import com.dge.universities.task.core.common.IoDispatcher
import com.dge.universities.task.feature.universitiesList.domain.repository.UniversitiesRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class RefreshUniversitiesUseCase
    @Inject
    constructor(
        private val repository: UniversitiesRepository,
        @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
    ) {
        suspend operator fun invoke() =
            withContext(ioDispatcher) {
                repository.refreshUniversities()
            }
    }
