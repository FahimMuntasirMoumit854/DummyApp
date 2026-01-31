package com.example.myapp

/**
 * Sealed class representing bottom navigation items
 * Each item has a unique route, icon, and label for navigation
 */
sealed class BottomNavItem(
    val route: String,
    val icon: String,
    val label: String
) {
    // Home navigation item
    object Home : BottomNavItem("home", "🏠", "Home")

    // Courses navigation item
    object Courses : BottomNavItem("courses", "📚", "Courses")

    // Community navigation item
    object Community : BottomNavItem("community", "👥", "Community")

    // Profile navigation item
    object Profile : BottomNavItem("profile", "👤", "Profile")

    companion object {
        /**
         * Get all bottom navigation items as a list
         * @return List of all BottomNavItem objects
         */
        fun getAll() = listOf(Home, Courses, Community, Profile)
    }
}