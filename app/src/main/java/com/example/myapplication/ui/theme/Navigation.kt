package com.example.myapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun AppNavigation(themePreferences: ThemePreferences) {
    val currentPage = remember { mutableStateOf("welcome") }
    val selectedBottomNav = remember { mutableStateOf("home") }

    // SharedPreferences থেকে সেভ করা থিম লোড করো
    val isDarkMode = remember {
        mutableStateOf(themePreferences.isDarkMode())
    }

    val currentTheme = if (isDarkMode.value) DarkTheme else LightTheme

    when (currentPage.value) {
        "welcome" -> WelcomeScreen(
            onLoginClick = { currentPage.value = "main" },
            theme = currentTheme,
            isDarkMode = isDarkMode,
            onThemeToggle = {
                isDarkMode.value = !isDarkMode.value
                // নতুন পছন্দ সেভ করো
                themePreferences.setDarkMode(isDarkMode.value)
            }
        )
        "main" -> MainScreen(
            selectedBottomNav = selectedBottomNav,
            onPageChange = { selectedBottomNav.value = it },
            theme = currentTheme,
            isDarkMode = isDarkMode,
            onThemeToggle = {
                isDarkMode.value = !isDarkMode.value
                // নতুন পছন্দ সেভ করো
                themePreferences.setDarkMode(isDarkMode.value)
            }
        )
    }
}
