package com.d.h.themoviedb_poc.network.core

/**
 * Callback returned by [NetworkManager.execute].
 * Modelled after the classic listener pattern used 5-6 years ago.
 */
interface NetworkCallback {
    fun onSuccess(json: String)
    fun onError(exception: Exception)
}

