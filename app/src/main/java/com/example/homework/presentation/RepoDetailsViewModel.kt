package com.example.homework.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework.data.mock.MockData
import com.example.homework.data.models.RepositoryResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RepoDetailsViewModel : ViewModel() {

    private val _selectedRepository = MutableStateFlow<RepositoryResponse?>(null)
    val selectedRepository: StateFlow<RepositoryResponse?> = _selectedRepository.asStateFlow()

    fun loadRepository(id: Long) {
        viewModelScope.launch {
            _selectedRepository.value = MockData.repositories.find { it.id == id }
        }
    }
}
