package com.d.h.ui.datasource

import com.d.h.ui.model.MovieDetailsUiModel
import com.d.h.ui.model.MovieUiModel

/**
 * Contract between the :ui layer and the outside world.
 * :ui never imports anything from :app — it only knows this interface.
 * The implementation lives in :app and is injected via [MovieViewModelFactory].
 */
interface MovieDataSource {
    suspend fun getPopularMovies(): List<MovieUiModel>
    suspend fun searchMovies(query: String): List<MovieUiModel>
    suspend fun getMovieDetails(movieId: Int): MovieDetailsUiModel
}

