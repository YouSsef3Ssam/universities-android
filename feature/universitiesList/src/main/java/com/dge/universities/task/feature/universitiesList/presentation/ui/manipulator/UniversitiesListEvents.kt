package com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator

import com.dge.universities.task.feature.universitiesList.presentation.model.UniversityUI

internal sealed interface UniversitiesListEvents {
    class UniversityItemClicked(val university: UniversityUI) : UniversitiesListEvents

    object RetryButtonClicked : UniversitiesListEvents
}
