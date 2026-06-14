package com.dge.universities.task.feature.universitiesList.presentation.ui

import androidx.navigation.NavGraphBuilder
import com.dge.universities.task.core.navigation.entry.UniversitiesListEntry
import com.dge.universities.task.core.navigation.extensions.dgeComposable
import com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator.UniversitiesListNavigationActionCallbacks

fun NavGraphBuilder.universitiesListRoute(navigationCallbacks: (UniversitiesListNavigationActionCallbacks) -> Unit) {
    dgeComposable<UniversitiesListEntry> {
        UniversitiesListRoute(navigationCallbacks = navigationCallbacks)
    }
}
