package com.example.homework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import com.example.homework.data.remote.api.GithubApi
import com.example.homework.data.repository.GithubRepositoryImpl
import com.example.homework.domain.GetReadmeUseCase
import com.example.homework.domain.GetRepositoryUseCase
import com.example.homework.domain.SearchRepositoriesUseCase
import com.example.homework.navigation.AppNavGraph
import com.example.homework.presentation.RepoViewModel
import com.example.homework.ui.theme.AppTheme
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = createViewModel()

        setContent {
            AppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    AppNavGraph(
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }

    private fun createViewModel(): RepoViewModel {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(GithubApi::class.java)
        val repo = GithubRepositoryImpl(api)

        return RepoViewModel(
            searchRepositoriesUseCase = SearchRepositoriesUseCase(repo),
            getRepositoryUseCase = GetRepositoryUseCase(repo),
            getReadmeUseCase = GetReadmeUseCase(repo)
        )
    }
}