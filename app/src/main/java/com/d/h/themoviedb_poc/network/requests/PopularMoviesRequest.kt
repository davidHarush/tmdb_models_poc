package com.d.h.themoviedb_poc.network.requests

import com.d.h.themoviedb_poc.network.core.BaseRequest

class PopularMoviesRequest(private val page: Int = 1) : BaseRequest() {

    override val endpoint: String = "/movie/popular"

    override val queryParams: Map<String, String>
        get() = mapOf("page" to page.toString())
}

