package com.dge.universities.task.core.ui.foundation.colorSystem.colorScheme

import androidx.compose.runtime.Composable
import com.dge.universities.task.core.ui.foundation.colorSystem.palette.LightColorPalette

@Composable
internal fun universityLightColorScheme(): ColorScheme {
    return ColorScheme(
        primary =
            ColorScheme.PrimaryColors(
                primary = LightColorPalette.Primary,
            ),
        secondary =
            ColorScheme.SecondaryColors(
                secondary = LightColorPalette.Secondary,
            ),
        content =
            ColorScheme.ContentColors(
                black100 = LightColorPalette.Black100,
                black80 = LightColorPalette.Black80,
            ),
        base =
            ColorScheme.BaseColors(
                black = LightColorPalette.Black,
                white = LightColorPalette.White,
                background = LightColorPalette.Background,
                transparent = LightColorPalette.Transparent,
                surface = LightColorPalette.Surface,
            ),
    )
}
