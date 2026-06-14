package com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator

import com.dge.universities.task.core.navigation.args.UniversityArgs

sealed interface UniversitiesListNavigationActionCallbacks {
    class NavigateToDetails(val university: UniversityArgs) : UniversitiesListNavigationActionCallbacks
}
