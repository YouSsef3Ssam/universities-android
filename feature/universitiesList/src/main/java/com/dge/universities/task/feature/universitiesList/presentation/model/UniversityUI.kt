package com.dge.universities.task.feature.universitiesList.presentation.model

internal class UniversityUI(
    val alphaTwoCode: String,
    val country: String,
    val domains: List<String>,
    val name: String,
    val stateProvince: String?,
    val webPages: List<String>,
)
