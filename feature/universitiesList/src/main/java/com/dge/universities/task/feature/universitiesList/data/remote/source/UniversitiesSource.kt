package com.dge.universities.task.feature.universitiesList.data.remote.source

import com.dge.universities.task.feature.universitiesList.data.remote.dto.UniversityResponseDto

internal interface UniversitiesSource {
    suspend fun getUniversities(country: String): List<UniversityResponseDto>
}
