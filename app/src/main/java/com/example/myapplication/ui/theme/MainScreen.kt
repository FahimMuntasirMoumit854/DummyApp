package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(
    selectedBottomNav: MutableState<String>,
    onPageChange: (String) -> Unit,
    theme: AppTheme,
    isDarkMode: MutableState<Boolean>,
    onThemeToggle: () -> Unit,
    onCourseSelect: (Course) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.backgroundColor)
    ) {
        // টপ বার
        TopBarWithToggle(
            isDarkMode = isDarkMode.value,
            onThemeToggle = onThemeToggle,
            theme = theme
        )

        // স্ক্রোলযোগ্য কন্টেন্ট
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(theme.backgroundColor)
        ) {
            when (selectedBottomNav.value) {
                "home" -> HomeScreen(
                    onBackClick = {},
                    theme = theme,
                    isDarkMode = isDarkMode,
                    onThemeToggle = onThemeToggle,
                    onCourseSelect = onCourseSelect
                )
                "courses" -> CoursesScreen(theme = theme)
                "community" -> CommunityScreen(theme = theme)
                "profile" -> ProfileScreen(
                    onBackClick = {},
                    theme = theme
                )
                else -> HomeScreen(
                    onBackClick = {},
                    theme = theme,
                    isDarkMode = isDarkMode,
                    onThemeToggle = onThemeToggle,
                    onCourseSelect = onCourseSelect
                )
            }
        }

        // বটম নেভিগেশন
        BottomNavigationBar(
            selectedItem = selectedBottomNav.value,
            onItemSelected = { item ->
                selectedBottomNav.value = item.route
                onPageChange(item.route)
            },
            theme = theme
        )
    }
}