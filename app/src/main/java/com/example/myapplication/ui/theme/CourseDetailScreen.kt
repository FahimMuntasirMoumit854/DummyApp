package com.example.myapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

@Composable
fun CourseDetailScreen(
    course: Course,
    theme: AppTheme,
    onEnrollClick: () -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.backgroundColor)
            .verticalScroll(rememberScrollState())
    ) {
        // বেক বাটন
        Button(
            onClick = onBackClick,
            modifier = Modifier
                .padding(16.dp)
                .height(50.dp)
                .fillMaxWidth(0.3f),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0D47A1)
            )
        ) {
            Text(
                text = "← Back",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        // কোর্স ইমেজ
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFE5E5E5))
        ) {
            Image(
                painter = rememberAsyncImagePainter(model = course.imageUrl),
                contentDescription = "Course Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
        }

        // কোর্সের তথ্য
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // কোর্সের নাম
            Text(
                text = course.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = theme.textColor,
                modifier = Modifier.padding(top = 16.dp)
            )

            // ডেস্ক্রিপশন
            Text(
                text = course.description,
                fontSize = 16.sp,
                color = theme.secondaryTextColor,
                modifier = Modifier.padding(top = 12.dp)
            )

            // ডিউরেশন
            Text(
                text = "⏱️ Duration: ${course.duration}",
                fontSize = 14.sp,
                color = theme.secondaryTextColor,
                modifier = Modifier.padding(top = 8.dp)
            )

            // প্রাইস
            Text(
                text = "💰 Price: ${course.price}",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00AA00),
                modifier = Modifier.padding(top = 16.dp)
            )

            // কোর্স বিস্তারিত
            Text(
                text = "📚 Course Details",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = theme.textColor,
                modifier = Modifier.padding(top = 24.dp)
            )

            Text(
                text = "This is a comprehensive course designed to help you master the fundamentals and advanced concepts. You will learn through interactive sessions, assignments, and practical projects.",
                fontSize = 14.sp,
                color = theme.secondaryTextColor,
                modifier = Modifier.padding(top = 12.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // এনরোল বাটন - বড় এবং স্পষ্ট
            Button(
                onClick = onEnrollClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00AA00)
                )
            ) {
                Text(
                    text = "Enroll Now",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}