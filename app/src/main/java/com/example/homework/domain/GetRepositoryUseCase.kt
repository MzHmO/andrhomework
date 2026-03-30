package com.example.homework.domain

import com.example.homework.data.models.Repository
import com.example.homework.data.repository.GithubRepository
import com.example.homework.data.remote.result.ApiResult

class GetRepositoryUseCase(
    private val repository: GithubRepository
) {
    suspend operator fun invoke(owner: String, repo: String): ApiResult<Repository> {
        return repository.getRepository(owner, repo)
    }
}