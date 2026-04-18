package com.example.homework.data.repository

import com.example.homework.data.models.Repository
import com.example.homework.data.remote.result.ApiResult

interface GithubRepository {
    suspend fun searchRepositories(
        query: String,
        sort: String,
        order: String,
        perPage: Int,
        page: Int
    ): ApiResult<List<Repository>>

    suspend fun getRepository(owner: String, repo: String): ApiResult<Repository>

    suspend fun getReadme(owner: String, repo: String): ApiResult<String>
}