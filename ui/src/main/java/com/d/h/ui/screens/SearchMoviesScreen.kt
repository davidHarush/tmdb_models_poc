package com.d.h.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.d.h.ui.viewmodel.MovieViewModel
import com.d.h.ui.viewmodel.UiState

@Composable
fun SearchMoviesScreen(
    viewModel: MovieViewModel,
    onMovieClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.searchResults.collectAsState()
    var queryText by remember { mutableStateOf(viewModel.currentQuery) }
    val keyboard = LocalSoftwareKeyboardController.current

    fun doSearch() {
        keyboard?.hide()
        viewModel.searchMovies(queryText)
    }

    Column(modifier = modifier.fillMaxSize()) {
        OutlinedTextField(
            value = queryText,
            onValueChange = { queryText = it },
            label = { Text("Search movies…") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (queryText.isNotEmpty()) {
                    IconButton(onClick = {
                        queryText = ""
                        viewModel.clearSearch()
                    }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear")
                    }
                }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { doSearch() }),
            modifier = Modifier.fillMaxWidth().padding(12.dp)
        )

        Box(modifier = Modifier.fillMaxSize()) {
            when (val s = state) {
                is UiState.Idle ->
                    Text(
                        text = "Type a movie name and press search",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.align(Alignment.Center)
                    )
                is UiState.Loading ->
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is UiState.Error ->
                    Text(
                        text = "Error: ${s.message}",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center).padding(16.dp)
                    )
                is UiState.Success ->
                    if (s.data.isEmpty()) {
                        Text(
                            text = "No results for \"${viewModel.currentQuery}\"",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        MovieList(movies = s.data, onMovieClick = onMovieClick)
                    }
            }
        }
    }
}

