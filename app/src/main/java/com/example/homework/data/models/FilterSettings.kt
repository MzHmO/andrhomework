package com.example.homework.data.models

data class FilterSettings(
    val sortBy: String = "stars",
    val order: String = "desc",
    val language: String = ""
) {
    val isDefault: Boolean
        get() = sortBy == "stars" && order == "desc" && language.isEmpty()
}
