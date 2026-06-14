package com.dge.universities.task.core.ui.foundation.type

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle

@Immutable
class Typography(
    val display: Display,
    val heading: Heading,
    val body: Body,
    val content: Content,
    val paragraph: Paragraph,
) {
    @Immutable
    class Display(
        val d1: TextStyle,
        val d2: TextStyle,
        val d3: TextStyle,
    )

    @Immutable
    class Heading(
        val h1: TextStyle,
        val h2: TextStyle,
        val h3: TextStyle,
        val h4: TextStyle,
    )

    @Immutable
    class Body(
        val b1: TextStyle,
        val b2: TextStyle,
        val b3: TextStyle,
        val b4: TextStyle,
    )

    @Immutable
    class Content(
        val c1: TextStyle,
        val c2: TextStyle,
        val c3: TextStyle,
        val c4: TextStyle,
    )

    @Immutable
    class Paragraph(
        val p1: TextStyle,
        val p2: TextStyle,
        val p3: TextStyle,
        val p4: TextStyle,
    )
}
