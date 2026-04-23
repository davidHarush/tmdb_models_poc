package com.d.h.themoviedb_poc.network.core

/**
 * Describes an API request — endpoint, query params, and URL assembly.
 * Does NOT execute itself; execution is delegated to [NetworkManager].
 */
abstract class BaseRequest {

    companion object {
        const val API_KEY  = "TMDB_API_KEY_REMOVED"
        const val BASE_URL = "https://api.themoviedb.org/3"
    }

    /** The endpoint path, e.g. "/movie/popular" */
    abstract val endpoint: String

    /**
     * Optional query parameters (api_key is appended automatically by NetworkManager).
     * e.g. mapOf("query" to "Avengers", "page" to "1")
     */
    open val queryParams: Map<String, String> get() = emptyMap()

    /** Builds the full URL string ready to be used by NetworkManager. */
    fun buildUrl(): String {
        val params = mutableMapOf("api_key" to API_KEY)
        params.putAll(queryParams)
        val query = params.entries.joinToString("&") { (k, v) ->
            "${k.urlEncode()}=${v.urlEncode()}"
        }
        return "$BASE_URL$endpoint?$query"
    }

    private fun String.urlEncode(): String =
        java.net.URLEncoder.encode(this, "UTF-8")
}
