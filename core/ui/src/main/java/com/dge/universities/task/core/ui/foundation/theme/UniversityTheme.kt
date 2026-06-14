package com.dge.universities.task.core.ui.foundation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.dge.universities.task.core.ui.foundation.colorSystem.colorScheme.ColorScheme
import com.dge.universities.task.core.ui.foundation.colorSystem.colorScheme.LocalColorScheme
import com.dge.universities.task.core.ui.foundation.colorSystem.colorScheme.universityDarkColorScheme
import com.dge.universities.task.core.ui.foundation.colorSystem.colorScheme.universityLightColorScheme
import com.dge.universities.task.core.ui.foundation.theme.UniversityTheme.typography
import com.dge.universities.task.core.ui.foundation.type.LocalTypography
import com.dge.universities.task.core.ui.foundation.type.Typography

@Composable
fun UniversityTheme(
    isDark: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalColorScheme provides if (isDark) universityDarkColorScheme() else universityLightColorScheme(),
        LocalTypography provides typography,
    ) {
        content()
    }
}

object UniversityTheme {
    val colors: ColorScheme
        @Composable
        get() = LocalColorScheme.current

    val typography: Typography
        @Composable
        get() = LocalTypography.current
}
