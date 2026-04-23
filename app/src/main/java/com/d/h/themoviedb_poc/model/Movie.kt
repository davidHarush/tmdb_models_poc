package com.d.h.themoviedb_poc.model

import com.google.gson.annotations.SerializedName

data class Movie(
    @SerializedName("id")           val id: Int,
    @SerializedName("title")        val title: String,
    @SerializedName("overview")     val overview: String,
    @SerializedName("poster_path")  val posterPath: String?,
    @SerializedName("vote_average") val voteAverage: Double,
    @SerializedName("release_date") val releaseDate: String?
) {
    val fullPosterUrl: String?
        get() = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }
}

