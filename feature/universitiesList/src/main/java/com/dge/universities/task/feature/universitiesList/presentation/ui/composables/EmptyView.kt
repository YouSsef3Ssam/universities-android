package com.dge.universities.task.feature.universitiesList.presentation.ui.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.dge.universities.task.core.localization.R
import com.dge.universities.task.core.ui.foundation.theme.UniversityTheme

@Composable
internal fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.universities_list_no_universities_found_label),
            textAlign = TextAlign.Center,
            style = UniversityTheme.typography.body.b1,
            color = UniversityTheme.colors.content.black80,
        )
    }
}
