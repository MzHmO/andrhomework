package com.example.homework.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework.data.mock.MockData
import com.example.homework.data.models.RepositoryResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RepositoriesViewModel : ViewModel() {

    private val _repositories = MutableStateFlow<List<RepositoryResponse>>(emptyList())
    val repositories: StateFlow<List<RepositoryResponse>> = _repositories.asStateFlow()

    init {
        loadRepositories()
    }

    private fun loadRepositories() {
        viewModelScope.launch {
            _repositories.value = MockData.repositories
        }
    }
}
