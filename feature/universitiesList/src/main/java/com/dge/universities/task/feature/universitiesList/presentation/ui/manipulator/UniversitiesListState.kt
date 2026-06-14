package com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator

import com.dge.universities.task.feature.universitiesList.presentation.model.UniversityUI

internal data class UniversitiesListState(
    val isLoading: Boolean = true,
    val error: Throwable? = null,
    val universities: List<UniversityUI>? = null,
)
