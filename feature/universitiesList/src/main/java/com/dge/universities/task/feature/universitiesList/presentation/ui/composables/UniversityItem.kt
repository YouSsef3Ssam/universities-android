package com.dge.universities.task.feature.universitiesList.presentation.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dge.universities.task.core.ui.foundation.theme.UniversityTheme
import com.dge.universities.task.feature.universitiesList.presentation.model.UniversityUI

@Composable
internal fun UniversityItem(
    university: UniversityUI,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        colors =
            CardDefaults.elevatedCardColors(
                containerColor = UniversityTheme.colors.base.surface,
            ),
        onClick = onClick,
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.School,
                contentDescription = null,
                tint = UniversityTheme.colors.primary.primary,
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = university.name,
                    style = UniversityTheme.typography.heading.h4,
                    color = UniversityTheme.colors.content.black100,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text =
                        buildString {
                            university.stateProvince?.let {
                                append(it)
                                append(", ")
                            }
                            append(university.country)
                        },
                    style = UniversityTheme.typography.body.b4,
                    color = UniversityTheme.colors.content.black80,
                )

                university.domains.firstOrNull()?.let { domain ->
                    Spacer(
                        modifier = Modifier.height(2.dp),
                    )
                    Text(
                        text = domain,
                        style = UniversityTheme.typography.body.b4,
                        color = UniversityTheme.colors.secondary.secondary,
                    )
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = UniversityTheme.colors.content.black80,
            )
        }
    }
}
