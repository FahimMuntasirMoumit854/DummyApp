package com.example.myapp

import androidx.compose.ui.graphics.Color

data class AppTheme(
    val backgroundColor: Color,
    val textColor: Color,
    val cardBackgroundColor: Color,
    val secondaryTextColor: Color,
    val surfaceColor: Color,
    val isDark: Boolean
)

// Light Mode রং
val LightTheme = AppTheme(
    backgroundColor = Color(0xFFF5F5F5),
    textColor = Color(0xFF333333),
    cardBackgroundColor = Color.White,
    secondaryTextColor = Color(0xFF666666),
    surfaceColor = Color(0xFFFFFFFF),
    isDark = false
)

// Dark Mode রং
val DarkTheme = AppTheme(
    backgroundColor = Color(0xFF1A1A1A),
    textColor = Color(0xFFFFFFFF),
    cardBackgroundColor = Color(0xFF2D2D2D),
    secondaryTextColor = Color(0xFFB3B3B3),
    surfaceColor = Color(0xFF1F1F1F),
    isDark = true
)
