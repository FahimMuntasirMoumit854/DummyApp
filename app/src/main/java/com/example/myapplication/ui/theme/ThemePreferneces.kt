package com.example.myapp

import android.content.Context
import android.content.SharedPreferences

class ThemePreferences(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("theme_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val THEME_KEY = "is_dark_mode"
    }

    fun setDarkMode(isDark: Boolean) {
        sharedPreferences.edit().putBoolean(THEME_KEY, isDark).apply()
    }

    fun isDarkMode(): Boolean {
        return sharedPreferences.getBoolean(THEME_KEY, false)
    }
}