    package com.example.homework.presentation
    
    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.viewModelScope
    import com.example.homework.data.models.FilterSettings
    import com.example.homework.data.models.Repository
    import com.example.homework.data.remote.result.ApiResult
    import com.example.homework.data.repository.FavoritesRepository
    import com.example.homework.data.repository.FilterRepository
    import com.example.homework.domain.GetRepositoryUseCase
    import com.example.homework.domain.GetReadmeUseCase
    import com.example.homework.domain.SearchRepositoriesUseCase
    import kotlinx.coroutines.flow.MutableStateFlow
    import kotlinx.coroutines.flow.StateFlow
    import kotlinx.coroutines.flow.asStateFlow
    import kotlinx.coroutines.flow.first
    import kotlinx.coroutines.launch

    class RepoViewModel(
        private val searchRepositoriesUseCase: SearchRepositoriesUseCase,
        private val getRepositoryUseCase: GetRepositoryUseCase,
        private val getReadmeUseCase: GetReadmeUseCase,
        private val filterRepository: FilterRepository,
        private val favoritesRepository: FavoritesRepository
    ) : ViewModel() {

        companion object {
            private const val DEFAULT_SEARCH_QUERY = "urfu"
        }

        private val _repositories = MutableStateFlow<List<Repository>>(emptyList())
        val repositories: StateFlow<List<Repository>> = _repositories.asStateFlow()
    
        private val _selectedRepository = MutableStateFlow<Repository?>(null)
        val selectedRepository: StateFlow<Repository?> = _selectedRepository.asStateFlow()
    
        private val _loadingState = MutableStateFlow<ApiResult<Unit>>(ApiResult.Loading)
        val loadingState: StateFlow<ApiResult<Unit>> = _loadingState.asStateFlow()
    
        private val _repoDetailsState = MutableStateFlow<ApiResult<Unit>>(ApiResult.Success(Unit))
        val repoDetailsState: StateFlow<ApiResult<Unit>> = _repoDetailsState.asStateFlow()
    
        private val _searchQuery = MutableStateFlow(DEFAULT_SEARCH_QUERY)
        val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
        init {
            loadRepositories()
        }

        fun loadRepositories(query: String = _searchQuery.value) {
            viewModelScope.launch {
                _loadingState.value = ApiResult.Loading
                _searchQuery.value = query
                
                val settings = filterRepository.filterSettingsFlow.first()
                val finalQuery = if (settings.language.isNotBlank()) {
                    "$query language:${settings.language}"
                } else query
    
                when (val result = searchRepositoriesUseCase(query = finalQuery, sort = settings.sortBy, order = settings.order)) {
                    is ApiResult.Success -> {
                        _repositories.value = result.data
                        _loadingState.value = ApiResult.Success(Unit)
                    }
                    is ApiResult.Error -> {
                        _loadingState.value = ApiResult.Error(result.message)
                    }
                    ApiResult.Loading -> {
                        _loadingState.value = ApiResult.Loading
                    }
                }
            }
        }

        fun selectRepository(repository: Repository) {
            viewModelScope.launch {
                _selectedRepository.value = repository
                _repoDetailsState.value = ApiResult.Loading
    
                when (val result = getRepositoryUseCase(repository.owner, repository.name)) {
                    is ApiResult.Success -> {
                        val repoWithDetails = result.data
                        loadReadmeForRepo(repoWithDetails)
                    }
                    is ApiResult.Error -> {
                        _repoDetailsState.value = ApiResult.Error(result.message)
                    }
                    ApiResult.Loading -> {
                        _repoDetailsState.value = ApiResult.Loading
                    }
                }
            }
        }

        private suspend fun loadReadmeForRepo(repo: Repository) {
            when (val readmeResult = getReadmeUseCase(repo.owner, repo.name)) {
                is ApiResult.Success -> {
                    _selectedRepository.value = repo.copy(readme = readmeResult.data)
                    _repoDetailsState.value = ApiResult.Success(Unit)
                }
                is ApiResult.Error -> {
                    _selectedRepository.value = repo.copy(
                        readme = "Не удалось загрузить README: ${readmeResult.message}"
                    )
                    _repoDetailsState.value = ApiResult.Success(Unit)
                }
                ApiResult.Loading -> {}
            }
        }

        fun clearSelection() {
            viewModelScope.launch {
                _selectedRepository.value = null
                _repoDetailsState.value = ApiResult.Success(Unit)
            }
        }

        fun refreshRepositories() {
            loadRepositories(_searchQuery.value)
        }

        fun refreshDetails() {
            val currentRepo = _selectedRepository.value
            if (currentRepo != null) {
                selectRepository(currentRepo)
            }
        }

        fun addFavorite(repository: Repository) {
            viewModelScope.launch {
                favoritesRepository.addFavorite(repository)
            }
        }

        fun removeFavorite(repository: Repository) {
            viewModelScope.launch {
                favoritesRepository.removeFavorite(repository.id)
            }
        }

        fun isFavorite(id: Long) = favoritesRepository.isFavorite(id)
    }