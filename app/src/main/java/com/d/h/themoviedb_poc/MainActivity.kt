package com.d.h.themoviedb_poc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.d.h.themoviedb_poc.datasource.MovieRepositoryDataSource
import com.d.h.ui.MovieApp
import com.d.h.ui.viewmodel.MovieViewModelFactory

/**
 * Thin entry point in :app.
 * Creates the concrete [MovieRepositoryDataSource], wraps it in [MovieViewModelFactory],
 * and passes the factory to [MovieApp] from :ui.
 *
 * Dependency direction:  :app → :ui   (one-way, no circular dep)
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val factory = MovieViewModelFactory(MovieRepositoryDataSource())
        setContent {
            MovieApp(factory = factory)
        }
    }
}

