package com.dge.universities.task.feature.universitiesList.data.mappers

import com.dge.universities.task.feature.universitiesList.data.local.entities.UniversityEntity
import com.dge.universities.task.feature.universitiesList.data.remote.dto.UniversityResponseDto

internal fun UniversityResponseDto.toEntity(): UniversityEntity {
    return UniversityEntity(
        id = toString(),
        alphaTwoCode = alphaTwoCode.orEmpty(),
        country = country.orEmpty(),
        domains = domains?.filterNotNull().orEmpty(),
        name = name.orEmpty(),
        stateProvince = stateProvince,
        webPages = webPages?.filterNotNull().orEmpty(),
    )
}
