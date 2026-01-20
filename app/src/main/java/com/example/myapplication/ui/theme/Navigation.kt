package com.example.myapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun AppNavigation() {
    val currentPage = remember { mutableStateOf("welcome") }

    when (currentPage.value) {
        "welcome" -> WelcomeScreen(
            onLoginClick = { currentPage.value = "home" }
        )
        "home" -> HomeScreen(
            onBackClick = { currentPage.value = "welcome" }
        )
    }
}
