// ==========================================
// File: TopBarWithToggle.kt
// ==========================================
package com.example.myapp

import android.view.inputmethod.InputMethodManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TopBarWithToggle(
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit,
    theme: AppTheme
) {
    val isSearchVisible = mutableStateOf(false)
    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(theme.backgroundColor)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // লোগো
        Text(
            text = "APAR'S",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF00B0FF)
        )

        // ডান পাশের বাটনগুলো
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(end = 8.dp)
        ) {
            // নোটিফিকেশন বাটন
            NotificationButton(theme = theme)

            // সার্চ বাটন
            SearchButton(
                theme = theme,
                onSearchClick = { isSearchVisible.value = true }
            )

            // থিম টগল বাটন
            ThemeToggleButton(
                isDarkMode = isDarkMode,
                onToggle = onThemeToggle,
                theme = theme
            )
        }
    }

    // সার্চ ডায়ালগ
    SearchDialog(
        isVisible = isSearchVisible,
        theme = theme,
        onClose = {
            isSearchVisible.value = false
            // Keyboard বন্ধ করো
            val imm = context.getSystemService(InputMethodManager::class.java)
            imm?.hideSoftInputFromWindow(null, 0)
        }
    )
}