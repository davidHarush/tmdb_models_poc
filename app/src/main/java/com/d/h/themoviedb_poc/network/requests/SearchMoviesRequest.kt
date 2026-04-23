package com.d.h.themoviedb_poc.network.requests

import com.d.h.themoviedb_poc.network.core.BaseRequest

class SearchMoviesRequest(private val query: String, private val page: Int = 1) : BaseRequest() {

    override val endpoint: String = "/search/movie"

    override val queryParams: Map<String, String>
        get() = mapOf(
            "query" to query,
            "page"  to page.toString()
        )
}

