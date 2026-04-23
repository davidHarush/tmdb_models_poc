package com.d.h.themoviedb_poc.repository

import com.d.h.themoviedb_poc.model.Movie
import com.d.h.themoviedb_poc.model.MovieDetails
import com.d.h.themoviedb_poc.network.core.NetworkCallback
import com.d.h.themoviedb_poc.network.core.NetworkManager
import com.d.h.themoviedb_poc.network.requests.MovieDetailsRequest
import com.d.h.themoviedb_poc.network.requests.MovieDetailsResponse
import com.d.h.themoviedb_poc.network.requests.PopularMoviesRequest
import com.d.h.themoviedb_poc.network.requests.PopularMoviesResponse
import com.d.h.themoviedb_poc.network.requests.SearchMoviesRequest
import com.d.h.themoviedb_poc.network.requests.SearchMoviesResponse
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

/**
 * Bridges the callback-based [NetworkManager] into suspend functions.
 * No DI — [NetworkManager] is used directly as a singleton object.
 */
class MovieRepository {

    suspend fun getPopularMovies(page: Int = 1): List<Movie> {
        val json = suspendCoroutine<String> { cont ->
            NetworkManager.execute(
                request  = PopularMoviesRequest(page),
                callback = object : NetworkCallback {
                    override fun onSuccess(json: String)       = cont.resume(json)
                    override fun onError(exception: Exception) = cont.resumeWithException(exception)
                }
            )
        }
        return PopularMoviesResponse(json).parse()
    }

    suspend fun searchMovies(query: String, page: Int = 1): List<Movie> {
        val json = suspendCoroutine<String> { cont ->
            NetworkManager.execute(
                request  = SearchMoviesRequest(query, page),
                callback = object : NetworkCallback {
                    override fun onSuccess(json: String)       = cont.resume(json)
                    override fun onError(exception: Exception) = cont.resumeWithException(exception)
                }
            )
        }
        return SearchMoviesResponse(json).parse()
    }

    suspend fun getMovieDetails(movieId: Int): MovieDetails {
        val json = suspendCoroutine<String> { cont ->
            NetworkManager.execute(
                request  = MovieDetailsRequest(movieId),
                callback = object : NetworkCallback {
                    override fun onSuccess(json: String)       = cont.resume(json)
                    override fun onError(exception: Exception) = cont.resumeWithException(exception)
                }
            )
        }
        return MovieDetailsResponse(json).parse()
    }
}
