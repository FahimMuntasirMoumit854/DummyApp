package com.example.myapp

import android.view.inputmethod.InputMethodManager
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SearchDialog(
    isVisible: MutableState<Boolean>,
    theme: AppTheme,
    onClose: () -> Unit
) {
    val searchQuery = mutableStateOf("")
    val allCourses = CourseRepository.getAllCourses()
    val focusRequester = remember { FocusRequester() }
    val context = LocalContext.current

    val filteredCourses = allCourses.filter { course ->
        searchQuery.value.isEmpty() ||
                course.name.contains(searchQuery.value, ignoreCase = true) ||
                course.description.contains(searchQuery.value, ignoreCase = true)
    }.takeIf { searchQuery.value.isNotEmpty() } ?: emptyList()

    if (isVisible.value) {
        LaunchedEffect(Unit) {
            focusRequester.requestFocus()
            val imm = context.getSystemService(InputMethodManager::class.java)
            imm?.showSoftInput(null, InputMethodManager.SHOW_IMPLICIT)
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.7f))
                .clickable { onClose() },
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .padding(top = 20.dp)
                    .background(theme.backgroundColor, RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(theme.cardBackgroundColor, RoundedCornerShape(8.dp))
                        .border(1.dp, Color(0xFF0D47A1), RoundedCornerShape(8.dp))
                        .padding(12.dp)
                ) {
                    if (searchQuery.value.isEmpty()) {
                        Text(
                            text = "Search courses...",
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    }

                    BasicTextField(
                        value = searchQuery.value,
                        onValueChange = { newValue ->
                            searchQuery.value = newValue
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester),
                        singleLine = true,
                        textStyle = TextStyle(
                            color = theme.textColor,
                            fontSize = 16.sp
                        )
                    )
                }

                if (searchQuery.value.isNotEmpty()) {
                    if (filteredCourses.isEmpty()) {
                        Text(
                            text = "No courses found",
                            color = theme.secondaryTextColor,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(top = 20.dp)
                        )
                    } else {
                        Text(
                            text = "Found ${filteredCourses.size} course(s)",
                            color = theme.textColor,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
                        )

                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                        ) {
                            items(filteredCourses) { course ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(theme.cardBackgroundColor, RoundedCornerShape(8.dp))
                                        .padding(12.dp)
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
                                        color = Color(0xFF0D47A1),
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}