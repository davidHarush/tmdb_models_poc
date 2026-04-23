package com.d.h.themoviedb_poc.datasource

import com.d.h.themoviedb_poc.mapper.MovieUiMapper
import com.d.h.themoviedb_poc.repository.MovieRepository
import com.d.h.ui.datasource.MovieDataSource
import com.d.h.ui.model.MovieDetailsUiModel
import com.d.h.ui.model.MovieUiModel

/**
 * Adapter: implements the :ui [MovieDataSource] interface using the legacy [MovieRepository].
 * This is the only class that bridges :app ↔ :ui.
 * :ui never sees MovieRepository — it only receives MovieUiModel / MovieDetailsUiModel.
 */
class MovieRepositoryDataSource : MovieDataSource {

    private val repository = MovieRepository()

    override suspend fun getPopularMovies(): List<MovieUiModel> =
        MovieUiMapper.toUiModelList(repository.getPopularMovies())

    override suspend fun searchMovies(query: String): List<MovieUiModel> =
        MovieUiMapper.toUiModelList(repository.searchMovies(query))

    override suspend fun getMovieDetails(movieId: Int): MovieDetailsUiModel =
        MovieUiMapper.toUiModel(repository.getMovieDetails(movieId))
}


