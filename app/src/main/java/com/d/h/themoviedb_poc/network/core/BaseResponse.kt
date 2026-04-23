package com.d.h.themoviedb_poc.network.core

/**
 * Every API response inherits from this class.
 * Subclasses receive the raw JSON and are responsible for parsing it
 * into a typed model via [parse].
 *
 * @param T The domain model type produced by this response.
 */
abstract class BaseResponse<T>(val rawJson: String) {

    /**
     * Parse [rawJson] into the desired domain model.
     * Implement with Gson or manual org.json parsing.
     */
    abstract fun parse(): T
}

