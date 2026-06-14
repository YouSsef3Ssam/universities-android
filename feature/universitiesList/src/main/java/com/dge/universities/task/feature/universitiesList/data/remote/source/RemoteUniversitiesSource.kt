package com.dge.universities.task.feature.universitiesList.data.remote.source

import com.dge.universities.task.feature.universitiesList.data.remote.api.UniversityService
import com.dge.universities.task.feature.universitiesList.data.remote.dto.UniversityResponseDto
import javax.inject.Inject

internal class RemoteUniversitiesSource
    @Inject
    constructor(private val service: UniversityService) :
    UniversitiesSource {
        override suspend fun getUniversities(country: String): List<UniversityResponseDto> =
            service.getUniversitiesByCountry(country = country)
    }
