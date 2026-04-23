package com.d.h.themoviedb_poc.network.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

/**
 * Central network manager — the single point responsible for executing HTTP requests.
 *
 * Usage:
 *   NetworkManager.execute(PopularMoviesRequest(), object : NetworkCallback {
 *       override fun onSuccess(json: String) { ... }
 *       override fun onError(exception: Exception) { ... }
 *   })
 *
 * Internally launches work on [Dispatchers.IO] and delivers the callback
 * on the calling dispatcher (main-safe via withContext).
 */
object NetworkManager {

    private const val TIMEOUT_MS = 15_000

    // Dedicated scope so requests survive individual ViewModel scopes if needed
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    /**
     * Executes [request] asynchronously and reports the result via [callback].
     *
     * @param request  The request describing the endpoint and query params.
     * @param callback Receives [NetworkCallback.onSuccess] with raw JSON on success,
     *                 or [NetworkCallback.onError] with the thrown exception on failure.
     */
    fun execute(request: BaseRequest, callback: NetworkCallback) {
        scope.launch {
            try {
                val json = performRequest(request.buildUrl())
                withContext(Dispatchers.Main) { callback.onSuccess(json) }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) { callback.onError(e) }
            }
        }
    }

    // ── Internal HTTP implementation ─────────────────────────────────────────

    private fun performRequest(urlString: String): String {
        val url = URL(urlString)
        val connection = url.openConnection() as HttpURLConnection
        return try {
            connection.requestMethod  = "GET"
            connection.connectTimeout = TIMEOUT_MS
            connection.readTimeout    = TIMEOUT_MS
            connection.setRequestProperty("Accept", "application/json")
            connection.connect()

            val code = connection.responseCode
            if (code !in 200..299) {
                throw NetworkException(code, "HTTP $code — $urlString")
            }

            BufferedReader(InputStreamReader(connection.inputStream)).use { reader ->
                reader.readText()
            }
        } finally {
            connection.disconnect()
        }
    }
}

