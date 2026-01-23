// File: HomeScreen.kt (সম্পূর্ণ ফিক্সড)
// ==========================================
package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onBackClick: () -> Unit,
    theme: AppTheme,
    isDarkMode: MutableState<Boolean> = mutableStateOf(false),
    onThemeToggle: () -> Unit = {}
) {
    val headerImage = CourseRepository.headerImage
    val courses = CourseRepository.getAllCourses()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.backgroundColor)
    ) {
        // হেডার ইমেজ
        item {
            HeaderSection(imageUrl = headerImage, theme = theme)
        }

        // টাইটেল
        item {
            Text(
                text = "Featured Courses",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = theme.textColor,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 20.dp)
            )
        }

        // কোর্সগুলো
        items(courses) { course ->
            CourseCard(course = course, theme = theme)
        }

        // বটম স্পেস
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            ) {}
        }
    }
}