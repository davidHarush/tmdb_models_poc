package com.d.h.themoviedb_poc.model

import com.google.gson.annotations.SerializedName

data class Genre(
    @SerializedName("id")   val id: Int,
    @SerializedName("name") val name: String
)

data class MovieDetails(
    @SerializedName("id")            val id: Int,
    @SerializedName("title")         val title: String,
    @SerializedName("overview")      val overview: String,
    @SerializedName("poster_path")   val posterPath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("vote_average")  val voteAverage: Double,
    @SerializedName("release_date")  val releaseDate: String?,
    @SerializedName("runtime")       val runtime: Int?,
    @SerializedName("tagline")       val tagline: String?,
    @SerializedName("genres")        val genres: List<Genre>
) {
    val fullPosterUrl: String?
        get() = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }

    val fullBackdropUrl: String?
        get() = backdropPath?.let { "https://image.tmdb.org/t/p/w780$it" }
}

