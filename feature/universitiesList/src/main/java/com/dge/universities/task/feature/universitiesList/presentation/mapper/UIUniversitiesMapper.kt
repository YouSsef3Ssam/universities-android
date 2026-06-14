package com.dge.universities.task.feature.universitiesList.presentation.mapper

import com.dge.universities.task.core.navigation.args.UniversityArgs
import com.dge.universities.task.feature.universitiesList.domain.model.DomainUniversity
import com.dge.universities.task.feature.universitiesList.presentation.model.UniversityUI

internal fun DomainUniversity.toUI(): UniversityUI =
    UniversityUI(
        alphaTwoCode = alphaTwoCode,
        country = country,
        domains = domains,
        name = name,
        stateProvince = stateProvince,
        webPages = webPages,
    )

internal fun UniversityUI.toArgs(): UniversityArgs =
    UniversityArgs(
        alphaTwoCode = alphaTwoCode,
        country = country,
        domains = domains,
        name = name,
        stateProvince = stateProvince,
        webPages = webPages,
    )
