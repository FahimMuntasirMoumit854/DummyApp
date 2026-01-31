package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchResultItem(
    course: Course,
    theme: AppTheme
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = theme.cardBackgroundColor,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(12.dp)
            .padding(bottom = 8.dp)
    ) {
        Text(
            text = course.name,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = theme.textColor
        )
        Text(
            text = course.description,
            fontSize = 12.sp,
            color = theme.secondaryTextColor,
            modifier = Modifier.padding(top = 4.dp)
        )
        Text(
            text = course.price,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = androidx.compose.ui.graphics.Color(0xFF0D47A1),
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
