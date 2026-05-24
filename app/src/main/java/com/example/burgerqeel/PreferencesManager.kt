package com.example.burgerqeel

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class PreferencesManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("restaurant_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveProfile(name: String, address: String, desc: String, hours: String) {
        sharedPreferences.edit().apply {
            putString("res_name", name)
            putString("res_address", address)
            putString("res_desc", desc)
            putString("res_hours", hours)
            apply()
        }
    }

    fun getProfile(): Map<String, String> {
        return mapOf(
            "name" to (sharedPreferences.getString("res_name", "Burger Qeel") ?: "Burger Qeel"),
            "address" to (sharedPreferences.getString("res_address", "Jl. Burger No. 1") ?: "Jl. Burger No. 1"),
            "desc" to (sharedPreferences.getString("res_desc", "The best burgers in town!") ?: "The best burgers in town!"),
            "hours" to (sharedPreferences.getString("res_hours", "08:00 - 22:00") ?: "08:00 - 22:00")
        )
    }

    fun isDarkMode(): Boolean {
        return sharedPreferences.getBoolean("dark_mode", false)
    }

    fun setDarkMode(enabled: Boolean) {
        sharedPreferences.edit().putBoolean("dark_mode", enabled).apply()
    }

    fun saveMenuItems(items: List<MenuItem>) {
        val json = gson.toJson(items)
        sharedPreferences.edit().putString("menu_items", json).apply()
    }

    fun getMenuItems(defaultItems: List<MenuItem>): List<MenuItem> {
        val json = sharedPreferences.getString("menu_items", null)
        return if (json != null) {
            val type = object : TypeToken<List<MenuItem>>() {}.type
            gson.fromJson(json, type)
        } else {
            defaultItems
        }
    }
}
