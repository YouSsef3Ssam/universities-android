package com.dge.universities.task.feature.main.presentation.ui.main.composables

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import com.dge.universities.task.core.navigation.entry.MainEntry
import com.dge.universities.task.core.navigation.entry.UniversitiesListEntry
import com.dge.universities.task.core.navigation.extensions.DgeNavHost
import com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator.UniversitiesListNavigationActionCallbacks
import com.dge.universities.task.feature.universitiesList.presentation.ui.universitiesListRoute
import com.dge.universities.task.feature.universityDetails.presentation.ui.UniversityDetailsActivity

@Composable
internal fun MainNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController,
) {
    val context = LocalContext.current
    DgeNavHost(
        modifier = modifier,
        navController = navController,
        route = MainEntry::class,
        startDestination = UniversitiesListEntry,
    ) {
        universitiesListRoute { action ->
            when (action) {
                is UniversitiesListNavigationActionCallbacks.NavigateToDetails -> {
                    val intent = UniversityDetailsActivity.newIntent(context, action.university)
                    context.startActivity(intent)
                }
            }
        }
    }
}
