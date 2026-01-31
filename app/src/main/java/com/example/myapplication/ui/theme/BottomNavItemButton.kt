package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Individual bottom navigation item button
 * Shows icon only when unselected, shows icon + label when selected
 * Supports theme colors for light/dark mode
 */
@Composable
fun BottomNavItemButton(
    item: BottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    theme: AppTheme  // ✅ ADDED: Theme parameter for color support
) {
    if (isSelected) {
        // যখন selected হয় - আইকন এবং লেবেল দুটোই দেখা যায়
        Box(
            modifier = Modifier
                .wrapContentSize()
                .clip(RoundedCornerShape(20.dp))
                .background(theme.cardBackgroundColor)  // ✅ FIXED: Use theme color
                .clickable { onClick() }
                .padding(horizontal = 20.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text(
                    text = item.icon,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = item.label,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = theme.textColor  // ✅ FIXED: Use theme text color
                )
            }
        }
    } else {
        // যখন unselected হয় - শুধু আইকন
        Box(
            modifier = Modifier
                .wrapContentSize()
                .clickable { onClick() }
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = item.icon,
                fontSize = 24.sp,
                color = theme.secondaryTextColor  // ✅ FIXED: Use theme secondary color
            )
        }
    }
}