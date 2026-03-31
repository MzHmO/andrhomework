package com.example.homework.domain

import com.example.homework.data.models.Repository
import com.example.homework.data.repository.GithubRepository
import com.example.homework.data.remote.result.ApiResult

class SearchRepositoriesUseCase(
    private val repository: GithubRepository
) {
    suspend operator fun invoke(
        query: String = "urfu",
        sort: String = "stars",
        order: String = "desc",
        perPage: Int = 30,
        page: Int = 1
    ): ApiResult<List<Repository>> {
        return repository.searchRepositories(query, sort, order, perPage, page)
    }
}