package com.example.spamshield.ui.theme

import androidx.compose.material3.Typography

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.sp

import com.example.spamshield.R

val SpaceGrotesk = FontFamily(

    Font(
        R.font.spacegrotesk_regular,
        FontWeight.Normal
    ),

    Font(
        R.font.spacegrotesk_medium,
        FontWeight.Medium
    ),

    Font(
        R.font.spacegrotesk_bold,
        FontWeight.Bold
    ),

    Font(
        R.font.spacegrotesk_semibold,
        FontWeight.SemiBold
    )
)

val AppTypography = Typography(

    headlineLarge = TextStyle(
        fontFamily = SpaceGrotesk,
        fontWeight = FontWeight.Bold,
        fontSize = 42.sp,
        letterSpacing = (-1).sp
    ),

    titleLarge = TextStyle(
        fontFamily = SpaceGrotesk,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = SpaceGrotesk,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp
    ),

    bodyMedium = TextStyle(
        fontFamily = SpaceGrotesk,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp
    )
)