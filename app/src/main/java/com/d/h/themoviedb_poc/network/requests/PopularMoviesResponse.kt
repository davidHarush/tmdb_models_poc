package com.d.h.themoviedb_poc.network.requests

import com.d.h.themoviedb_poc.model.Movie
import com.d.h.themoviedb_poc.network.core.BaseResponse
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName

class PopularMoviesResponse(rawJson: String) : BaseResponse<List<Movie>>(rawJson) {

    private data class Envelope(
        @SerializedName("results") val results: List<Movie>
    )

    override fun parse(): List<Movie> {
        return Gson().fromJson(rawJson, Envelope::class.java).results
    }
}

