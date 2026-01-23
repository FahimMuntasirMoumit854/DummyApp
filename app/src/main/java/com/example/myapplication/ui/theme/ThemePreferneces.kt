package com.example.myapp

import android.content.Context
import android.content.SharedPreferences

class ThemePreferences(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("theme_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val THEME_KEY = "is_dark_mode"
    }

    // ডার্ক মোড সেভ করো
    fun setDarkMode(isDark: Boolean) {
        sharedPreferences.edit().putBoolean(THEME_KEY, isDark).apply()
    }

    // সেভ করা ডার্ক মোড রিট্রিভ করো
    fun isDarkMode(): Boolean {
        return sharedPreferences.getBoolean(THEME_KEY, false)  // ডিফল্ট: light mode
    }
}