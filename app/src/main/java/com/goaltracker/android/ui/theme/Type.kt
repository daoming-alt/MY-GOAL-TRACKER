package com.goaltracker.android.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.goaltracker.android.R

// Set of Material typography styles to start with

val quickSand by lazy {
    FontFamily(
        Font(R.font.quicksand_regular),
        Font(R.font.quicksand_bold),
        Font(R.font.quicksand_light),
        Font(R.font.quicksand_medium),
        Font(R.font.quicksand_semibold),
    )
}

val dancingScript by lazy {
    FontFamily(
        Font(R.font.dancingscript_regular),
        Font(R.font.dancingscript_bold),
        Font(R.font.dancingscript_medium),
        Font(R.font.dancingscript_semibold),
    )
}


val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)