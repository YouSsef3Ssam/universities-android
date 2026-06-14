package com.dge.universities.task.core.ui.foundation.colorSystem.colorScheme

import androidx.compose.runtime.Composable
import com.dge.universities.task.core.ui.foundation.colorSystem.palette.DarkColorPalette

@Composable
internal fun universityDarkColorScheme(): ColorScheme {
    return ColorScheme(
        primary =
            ColorScheme.PrimaryColors(
                primary = DarkColorPalette.Primary,
            ),
        secondary =
            ColorScheme.SecondaryColors(
                secondary = DarkColorPalette.Secondary,
            ),
        content =
            ColorScheme.ContentColors(
                black100 = DarkColorPalette.Black100,
                black80 = DarkColorPalette.Black80,
            ),
        base =
            ColorScheme.BaseColors(
                black = DarkColorPalette.Black,
                white = DarkColorPalette.White,
                background = DarkColorPalette.Background,
                transparent = DarkColorPalette.Transparent,
                surface = DarkColorPalette.Surface,
            ),
    )
}
