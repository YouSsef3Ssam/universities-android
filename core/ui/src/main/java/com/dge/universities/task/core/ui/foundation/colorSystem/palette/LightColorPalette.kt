package com.dge.universities.task.core.ui.foundation.colorSystem.palette

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.res.colorResource
import com.dge.universities.task.core.ui.R

@Immutable
internal object LightColorPalette {
    /** ---------------- Primary ---------------- */
    val Primary
        @Composable
        get() = colorResource(R.color.primary)

    /** ---------------- Secondary ---------------- */
    val Secondary
        @Composable
        get() = colorResource(R.color.secondary)

    /** ---------------- Content ---------------- */
    val Black100
        @Composable
        get() = colorResource(R.color.black_100)
    val Black80
        @Composable
        get() = colorResource(R.color.black_80)

    /** ---------------- Base ---------------- */
    val Black
        @Composable
        get() = colorResource(R.color.black)
    val White
        @Composable
        get() = colorResource(R.color.white)
    val Background
        @Composable
        get() = colorResource(R.color.background)
    val Transparent
        @Composable
        get() = colorResource(R.color.transparent)
    val Surface
        @Composable
        get() = colorResource(R.color.surface)
}
