package com.dge.universities.task.feature.universitiesList.presentation.ui.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.dge.universities.task.core.ui.foundation.theme.UniversityTheme

@Composable
internal fun LoadingFullScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = UniversityTheme.colors.secondary.secondary)
    }
}
