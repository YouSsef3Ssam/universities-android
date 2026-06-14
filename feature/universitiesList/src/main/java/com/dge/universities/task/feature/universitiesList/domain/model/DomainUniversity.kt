package com.dge.universities.task.feature.universitiesList.domain.model

internal data class DomainUniversity(
    val alphaTwoCode: String,
    val country: String,
    val domains: List<String>,
    val name: String,
    val stateProvince: String?,
    val webPages: List<String>,
)
