package com.example.myapp

sealed class BottomNavItem(
    val route: String,
    val icon: String,
    val label: String
) {
    object Home : BottomNavItem("home", "🏠", "Home")
    object Courses : BottomNavItem("courses", "📚", "Courses")
    object Community : BottomNavItem("community", "👥", "Community")
    object Profile : BottomNavItem("profile", "👤", "Profile")

    companion object {
        fun getAll() = listOf(Home, Courses, Community, Profile)
    }
}
