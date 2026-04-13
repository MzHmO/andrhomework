package com.example.homework.data.models

/**
 * Модель данных, представляющая репозиторий GitHub
 */
data class RepositoryResponse(
    val id: Long,
    val name: String,
    val owner: String,
    val description: String,
    val stars: Int,
    val forks: Int,
    val language: String,
    val updatedAt: String,
    val license: String? = null,
    val topics: List<String> = emptyList(),
    val readme: String = ""
)
