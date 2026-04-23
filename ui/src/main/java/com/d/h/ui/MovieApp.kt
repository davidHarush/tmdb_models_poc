package com.d.h.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.d.h.ui.screens.MovieDetailsScreen
import com.d.h.ui.screens.PopularMoviesScreen
import com.d.h.ui.screens.SearchMoviesScreen
import com.d.h.ui.theme.MovieDbTheme
import com.d.h.ui.viewmodel.MovieViewModel

private sealed class Screen {
    object Popular : Screen()
    object Search  : Screen()
    data class Details(val movieId: Int) : Screen()
}

/**
 * Root composable for the :ui module.
 *
 * Receives [factory] from :app (MainActivity) — the factory wraps
 * MovieRepositoryDataSource which implements MovieDataSource.
 * :ui has zero imports from :app.
 */
@Composable
fun MovieApp(factory: ViewModelProvider.Factory) {
    MovieDbTheme {
        val viewModel: MovieViewModel = viewModel(factory = factory)
        var currentScreen by remember { mutableStateOf<Screen>(Screen.Popular) }
        var selectedTab   by remember { mutableIntStateOf(0) }

        if (currentScreen is Screen.Details) {
            MovieDetailsScreen(
                movieId   = (currentScreen as Screen.Details).movieId,
                viewModel = viewModel,
                onBack    = { currentScreen = if (selectedTab == 0) Screen.Popular else Screen.Search }
            )
            return@MovieDbTheme
        }

        Scaffold(
            modifier  = Modifier.fillMaxSize(),
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick  = { selectedTab = 0; currentScreen = Screen.Popular },
                        icon     = { Icon(Icons.Default.Home, contentDescription = "Popular") },
                        label    = { Text("Popular") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick  = { selectedTab = 1; currentScreen = Screen.Search },
                        icon     = { Icon(Icons.Default.Search, contentDescription = "Search") },
                        label    = { Text("Search") }
                    )
                }
            }
        ) { innerPadding ->
            when (currentScreen) {
                is Screen.Popular -> PopularMoviesScreen(
                    viewModel    = viewModel,
                    onMovieClick = { currentScreen = Screen.Details(it) },
                    modifier     = Modifier.padding(innerPadding)
                )
                is Screen.Search  -> SearchMoviesScreen(
                    viewModel    = viewModel,
                    onMovieClick = { currentScreen = Screen.Details(it) },
                    modifier     = Modifier.padding(innerPadding)
                )
                else -> {}
            }
        }
    }
}
