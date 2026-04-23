package com.d.h.themoviedb_poc.mapper

import com.d.h.themoviedb_poc.model.Movie
import com.d.h.themoviedb_poc.model.MovieDetails
import com.d.h.ui.model.MovieDetailsUiModel
import com.d.h.ui.model.MovieUiModel

/**
 * Lives in :app — the only place that knows BOTH sides:
 *   - Legacy domain models (Movie, MovieDetails) from :app
 *   - New UI models (MovieUiModel, MovieDetailsUiModel) from :ui
 *
 * :ui never sees this class. :app is the glue layer.
 */
object MovieUiMapper {

    fun toUiModel(movie: Movie): MovieUiModel = MovieUiModel(
        id        = movie.id,
        title     = movie.title,
        posterUrl = movie.fullPosterUrl.orEmpty(),
        rating    = "%.1f ⭐".format(movie.voteAverage),
        year      = movie.releaseDate?.take(4).orEmpty(),
        overview  = movie.overview.ifBlank { "No overview available." }
    )

    fun toUiModel(details: MovieDetails): MovieDetailsUiModel = MovieDetailsUiModel(
        id          = details.id,
        title       = details.title,
        posterUrl   = details.fullPosterUrl.orEmpty(),
        backdropUrl = details.fullBackdropUrl.orEmpty(),
        rating      = "%.1f ⭐".format(details.voteAverage),
        year        = details.releaseDate?.take(4).orEmpty(),
        runtime     = details.runtime?.let { "$it min" }.orEmpty(),
        tagline     = details.tagline.orEmpty(),
        overview    = details.overview.ifBlank { "No overview available." },
        genres      = details.genres.map { it.name }
    )

    fun toUiModelList(movies: List<Movie>): List<MovieUiModel> = movies.map(::toUiModel)
}

