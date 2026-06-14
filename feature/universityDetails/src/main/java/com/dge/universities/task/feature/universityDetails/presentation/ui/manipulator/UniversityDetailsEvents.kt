package com.dge.universities.task.feature.universityDetails.presentation.ui.manipulator

internal sealed interface UniversityDetailsEvents {
    object MissingUniversityData : UniversityDetailsEvents

    object BackButtonClicked : UniversityDetailsEvents

    object RefreshButtonClicked : UniversityDetailsEvents
}
