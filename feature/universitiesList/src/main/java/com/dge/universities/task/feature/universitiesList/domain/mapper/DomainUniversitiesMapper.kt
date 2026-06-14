package com.dge.universities.task.feature.universitiesList.domain.mapper

import com.dge.universities.task.feature.universitiesList.data.local.entities.UniversityEntity
import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity

internal fun UniversityEntity.toDomain(): DomainUniversity =
    DomainUniversity(
        alphaTwoCode = alphaTwoCode,
        country = country,
        domains = domains,
        name = name,
        stateProvince = stateProvince,
        webPages = webPages,
    )
