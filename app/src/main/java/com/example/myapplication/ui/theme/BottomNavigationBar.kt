package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bottom Navigation Bar component
 * Displays navigation items with theme support for light/dark mode
 */
@Composable
fun BottomNavigationBar(
    selectedItem: String,
    onItemSelected: (BottomNavItem) -> Unit,
    theme: AppTheme
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(theme.surfaceColor)  // ✅ FIXED: Use theme color instead of hardcoded
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomNavItem.getAll().forEach { item ->
            BottomNavItemButton(
                item = item,
                isSelected = selectedItem == item.route,
                onClick = { onItemSelected(item) },
                theme = theme  // ✅ FIXED: Pass theme to button component
            )
        }
    }
}