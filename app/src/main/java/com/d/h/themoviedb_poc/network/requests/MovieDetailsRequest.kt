package com.d.h.themoviedb_poc.network.requests

import com.d.h.themoviedb_poc.network.core.BaseRequest

class MovieDetailsRequest(private val movieId: Int) : BaseRequest() {

    override val endpoint: String = "/movie/$movieId"
}

