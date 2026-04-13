package com.example.homework.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.ui.res.stringResource
import com.example.homework.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.homework.presentation.components.RepoListItem
import com.example.homework.presentation.models.RepoItemDisplayModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    repositoriesViewModel: com.example.homework.presentation.RepositoriesViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    profileViewModel: com.example.homework.presentation.ProfileViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    settingsViewModel: com.example.homework.presentation.SettingsViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onRepoClick: (com.example.homework.data.models.RepositoryResponse) -> Unit,
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    val repositories = repositoriesViewModel.repositories.collectAsState().value

    val content: @Composable (PaddingValues) -> Unit = { paddingValues ->
        when (selectedTab) {
            0 -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        items(repositories) { repo ->
                            RepoListItem(
                                repository = RepoItemDisplayModel(
                                    id = repo.id,
                                    fullName = "${repo.owner}/${repo.name}",
                                    description = repo.description,
                                    stars = repo.stars.toString(),
                                    forks = repo.forks.toString(),
                                    language = repo.language
                                ),
                                onClick = { onRepoClick(repo) }
                            )
                        }
                    }
                }
            }
            1 -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    ProfileContent()
                }
            }
            2 -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    SettingsContent()
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (selectedTab) {
                            0 -> stringResource(id = R.string.tab_repositories)
                            1 -> stringResource(id = R.string.tab_profile)
                            2 -> stringResource(id = R.string.tab_settings)
                            else -> stringResource(id = R.string.tab_repositories)
                        }
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Info, contentDescription = stringResource(id = R.string.tab_repositories)) },
                    label = { Text(stringResource(id = R.string.tab_repositories)) },
                    selected = selectedTab == 0,
                    onClick = { onTabSelected(0) }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = stringResource(id = R.string.tab_profile)) },
                    label = { Text(stringResource(id = R.string.tab_profile)) },
                    selected = selectedTab == 1,
                    onClick = { onTabSelected(1) }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = stringResource(id = R.string.tab_settings)) },
                    label = { Text(stringResource(id = R.string.tab_settings)) },
                    selected = selectedTab == 2,
                    onClick = { onTabSelected(2) }
                )
            }
        },
        content = content
    )
}

@Composable
private fun ProfileContent() {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "StudentDeveloper",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Android разработчик",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Студент",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Статистика",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Репозитории: 20",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Подписчики: 42",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Подписки: 23",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun SettingsContent() {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Настройки",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Тема: Системная",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Язык: Русский",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Уведомления: Включены",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Это демонстрационный экран настроек",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}