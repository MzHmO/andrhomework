package com.example.homework.presentation.models

/**
 * Модель данных для отображения отдельного элемента репозитория в списке
 */
data class RepoItemDisplayModel(
    val id: Long,
    val fullName: String,
    val description: String,
    val stars: String,
    val forks: String,
    val language: String
)
