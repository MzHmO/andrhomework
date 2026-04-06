package com.example.homework.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.homework.presentation.FilterViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    viewModel: FilterViewModel = koinViewModel(),
    onApplyClick: () -> Unit
) {
    val settings by viewModel.settings.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Настройки поиска репозиториев", style = MaterialTheme.typography.titleLarge)

        // Sort By
        Text("Сортировать по:", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = settings.sortBy == "stars",
                onClick = { viewModel.updateSortBy("stars") },
                label = { Text("Звезды") }
            )
            FilterChip(
                selected = settings.sortBy == "forks",
                onClick = { viewModel.updateSortBy("forks") },
                label = { Text("Форки") }
            )
            FilterChip(
                selected = settings.sortBy == "updated",
                onClick = { viewModel.updateSortBy("updated") },
                label = { Text("Обновления") }
            )
        }

        Divider()

        // Order
        Text("Порядок:", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = settings.order == "desc",
                onClick = { viewModel.updateOrder("desc") },
                label = { Text("По убыванию") }
            )
            FilterChip(
                selected = settings.order == "asc",
                onClick = { viewModel.updateOrder("asc") },
                label = { Text("По возрастанию") }
            )
        }

        Divider()

        // Language
        Text("Язык программирования:", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = settings.language,
            onValueChange = { viewModel.updateLanguage(it) },
            label = { Text("Например: kotlin, java, python") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { viewModel.applyFilters(onComplete = onApplyClick) },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Готово")
        }
    }
}
