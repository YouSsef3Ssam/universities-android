package com.dge.universities.task.feature.universitiesList.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dge.universities.task.core.common.extensions.ObserveAsEvents
import com.dge.universities.task.core.localization.R
import com.dge.universities.task.feature.universitiesList.presentation.model.UniversityUI
import com.dge.universities.task.feature.universitiesList.presentation.ui.composables.EmptyState
import com.dge.universities.task.feature.universitiesList.presentation.ui.composables.ErrorState
import com.dge.universities.task.feature.universitiesList.presentation.ui.composables.LoadingFullScreen
import com.dge.universities.task.feature.universitiesList.presentation.ui.composables.UniversityItem
import com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator.UniversitiesListEvents
import com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator.UniversitiesListNavigationActionCallbacks
import com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator.UniversitiesListState
import com.dge.universities.task.feature.universitiesList.presentation.ui.manipulator.UniversitiesListViewModel

@Composable
internal fun UniversitiesListRoute(
    viewModel: UniversitiesListViewModel = hiltViewModel(),
    navigationCallbacks: (UniversitiesListNavigationActionCallbacks) -> Unit,
) {
    val state = viewModel.state.collectAsStateWithLifecycle().value
    UniversitiesListScreen(
        state = state,
        onEvents = viewModel::onEvent,
    )
    ObserveAsEvents(
        flow = viewModel.actions,
        onEvent = { navigationCallbacks(it) },
    )
}

@Composable
private fun UniversitiesListScreen(
    state: UniversitiesListState,
    onEvents: (UniversitiesListEvents) -> Unit,
) {
    val hasData = !state.universities.isNullOrEmpty()

    when {
        state.isLoading && !hasData -> {
            LoadingFullScreen()
        }

        state.error != null && !hasData -> {
            ErrorState(
                message = state.error.message ?: stringResource(R.string.error_general_message),
                onRetry = { onEvents(UniversitiesListEvents.RetryButtonClicked) },
            )
        }

        !state.isLoading && state.universities?.isEmpty() == true -> {
            EmptyState()
        }

        hasData -> {
            UniversitiesListContent(
                universities = state.universities,
                onUniversityClick = { onEvents(UniversitiesListEvents.UniversityItemClicked(it)) },
            )
        }
    }
}

@Composable
private fun UniversitiesListContent(
    universities: List<UniversityUI>,
    onUniversityClick: (UniversityUI) -> Unit,
) {
    LazyColumn(
        modifier =
            Modifier
                .fillMaxSize()
                .statusBarsPadding(),
        contentPadding =
            PaddingValues(
                horizontal = 16.dp,
                vertical = 12.dp,
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        itemsIndexed(
            items = universities,
            key = { index, item -> "${item.name}-$index" },
        ) { _, university ->
            UniversityItem(
                university = university,
                onClick = {
                    onUniversityClick(university)
                },
            )
        }
    }
}
