package com.dge.universities.task.core.ui.foundation.type

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.dge.universities.task.core.ui.R

private val poppinsFontFamily =
    FontFamily(
        Font(R.font.poppins_black, FontWeight.Black),
        Font(R.font.poppins_bold, FontWeight.Bold),
        Font(R.font.poppins_regular, FontWeight.Normal),
        Font(R.font.poppins_medium, FontWeight.Medium),
    )

private val typography: Typography
    get() {
        val fontFamily = poppinsFontFamily
        return Typography(
            display =
                Typography.Display(
                    d1 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 32.sp,
                        ),
                    d2 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 28.sp,
                        ),
                    d3 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 24.sp,
                        ),
                ),
            heading =
                Typography.Heading(
                    h1 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                        ),
                    h2 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                        ),
                    h3 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                        ),
                    h4 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                        ),
                ),
            body =
                Typography.Body(
                    b1 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 20.sp,
                        ),
                    b2 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 18.sp,
                        ),
                    b3 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                        ),
                    b4 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp,
                        ),
                ),
            content =
                Typography.Content(
                    c1 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 20.sp,
                        ),
                    c2 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 18.sp,
                        ),
                    c3 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                        ),
                    c4 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 14.sp,
                        ),
                ),
            paragraph =
                Typography.Paragraph(
                    p1 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                        ),
                    p2 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 15.sp,
                        ),
                    p3 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Normal,
                            fontSize = 15.sp,
                        ),
                    p4 =
                        TextStyle(
                            fontFamily = fontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 13.sp,
                        ),
                ),
        )
    }

internal val LocalTypography =
    staticCompositionLocalOf {
        typography
    }
