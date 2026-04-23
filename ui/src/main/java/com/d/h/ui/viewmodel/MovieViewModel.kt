package com.d.h.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.d.h.ui.datasource.MovieDataSource
import com.d.h.ui.model.MovieDetailsUiModel
import com.d.h.ui.model.MovieUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    object Idle    : UiState<Nothing>()
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

/**
 * Pure :ui ViewModel — zero imports from :app.
 * Receives data exclusively through [MovieDataSource] (interface defined in :ui).
 * The concrete implementation is injected from :app via [MovieViewModelFactory].
 */
class MovieViewModel(private val dataSource: MovieDataSource) : ViewModel() {

    // ── Popular Movies ───────────────────────────────────────────────────────
    private val _popularMovies = MutableStateFlow<UiState<List<MovieUiModel>>>(UiState.Idle)
    val popularMovies: StateFlow<UiState<List<MovieUiModel>>> = _popularMovies

    fun loadPopularMovies() {
        viewModelScope.launch {
            _popularMovies.value = UiState.Loading
            runCatching { dataSource.getPopularMovies() }
                .onSuccess { _popularMovies.value = UiState.Success(it) }
                .onFailure { _popularMovies.value = UiState.Error(it.message ?: "Unknown error") }
        }
    }

    // ── Search Movies ────────────────────────────────────────────────────────
    private val _searchResults = MutableStateFlow<UiState<List<MovieUiModel>>>(UiState.Idle)
    val searchResults: StateFlow<UiState<List<MovieUiModel>>> = _searchResults

    var currentQuery: String = ""
        private set

    fun searchMovies(query: String) {
        if (query.isBlank()) return
        currentQuery = query
        viewModelScope.launch {
            _searchResults.value = UiState.Loading
            runCatching { dataSource.searchMovies(query) }
                .onSuccess { _searchResults.value = UiState.Success(it) }
                .onFailure { _searchResults.value = UiState.Error(it.message ?: "Unknown error") }
        }
    }

    fun clearSearch() {
        currentQuery = ""
        _searchResults.value = UiState.Idle
    }

    // ── Movie Details ─────────────────────────────────────────────────────────
    private val _movieDetails = MutableStateFlow<UiState<MovieDetailsUiModel>>(UiState.Idle)
    val movieDetails: StateFlow<UiState<MovieDetailsUiModel>> = _movieDetails

    fun loadMovieDetails(movieId: Int) {
        viewModelScope.launch {
            _movieDetails.value = UiState.Loading
            runCatching { dataSource.getMovieDetails(movieId) }
                .onSuccess { _movieDetails.value = UiState.Success(it) }
                .onFailure { _movieDetails.value = UiState.Error(it.message ?: "Unknown error") }
        }
    }

    fun clearMovieDetails() {
        _movieDetails.value = UiState.Idle
    }
}

/**
 * Factory that receives the [MovieDataSource] implementation from :app
 * and wires it into [MovieViewModel] for Compose's viewModel() delegate.
 */
class MovieViewModelFactory(
    private val dataSource: MovieDataSource
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        MovieViewModel(dataSource) as T
}
