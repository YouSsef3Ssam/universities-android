package com.dge.universities.task.core.ui.foundation.colorSystem.colorScheme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
class ColorScheme(
    val primary: PrimaryColors,
    val content: ContentColors,
    val secondary: SecondaryColors,
    val base: BaseColors,
) {
    @Immutable
    class PrimaryColors(
        val primary: Color,
    )

    @Immutable
    class SecondaryColors(
        val secondary: Color,
    )

    @Immutable
    class ContentColors(
        val black100: Color,
        val black80: Color,
    )

    @Immutable
    class BaseColors(
        val white: Color,
        val black: Color,
        val background: Color,
        val transparent: Color,
        val surface: Color,
    )
}

internal val LocalColorScheme =
    staticCompositionLocalOf<ColorScheme> {
        error("No colors provided")
    }
