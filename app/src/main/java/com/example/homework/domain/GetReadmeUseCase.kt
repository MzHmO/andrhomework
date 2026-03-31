package com.example.homework.domain

import com.example.homework.data.repository.GithubRepository
import com.example.homework.data.remote.result.ApiResult

class GetReadmeUseCase(
    private val repository: GithubRepository
) {
    suspend operator fun invoke(owner: String, repo: String): ApiResult<String> {
        return repository.getReadme(owner, repo)
    }
}