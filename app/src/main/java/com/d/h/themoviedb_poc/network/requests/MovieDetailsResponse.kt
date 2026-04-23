package com.d.h.themoviedb_poc.network.requests

import com.d.h.themoviedb_poc.model.MovieDetails
import com.d.h.themoviedb_poc.network.core.BaseResponse
import com.google.gson.Gson

class MovieDetailsResponse(rawJson: String) : BaseResponse<MovieDetails>(rawJson) {

    override fun parse(): MovieDetails {
        return Gson().fromJson(rawJson, MovieDetails::class.java)
    }
}

