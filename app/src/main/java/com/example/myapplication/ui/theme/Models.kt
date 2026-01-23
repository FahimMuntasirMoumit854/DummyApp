// File 2: Models.kt
// ==========================================
package com.example.myapp

data class Course(
    val id: Int,
    val name: String,
    val price: String,
    val imageUrl: String,
    val description: String = "",
    val duration: String = ""
)

data class HomePageData(
    val headerImage: String,
    val courses: List<Course>
)
