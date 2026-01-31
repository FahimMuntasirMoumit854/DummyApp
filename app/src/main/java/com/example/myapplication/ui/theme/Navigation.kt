package com.example.myapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun AppNavigation(themePreferences: ThemePreferences) {
    val currentPage = remember { mutableStateOf("welcome") }
    val selectedBottomNav = remember { mutableStateOf("home") }
    val selectedCourse = remember { mutableStateOf<Course?>(null) }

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
                themePreferences.setDarkMode(isDarkMode.value)
            },
            onCourseSelect = { course ->
                selectedCourse.value = course
                currentPage.value = "courseDetail"
            }
        )
        "courseDetail" -> {
            selectedCourse.value?.let { course ->
                CourseDetailScreen(
                    course = course,
                    theme = currentTheme,
                    onEnrollClick = { currentPage.value = "payment" },
                    onBackClick = { currentPage.value = "main" }
                )
            }
        }
        "payment" -> {
            selectedCourse.value?.let { course ->
                PaymentScreen(
                    course = course,
                    theme = currentTheme,
                    onPaymentSuccess = { currentPage.value = "main" },
                    onBackClick = { currentPage.value = "courseDetail" }
                )
            }
        }
    }
}