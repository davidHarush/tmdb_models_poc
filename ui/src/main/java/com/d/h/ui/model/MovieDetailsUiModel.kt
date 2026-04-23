package com.d.h.ui.model

/**
 * UI-ready representation of full movie details.
 * All fields are pre-formatted — no logic inside Composables.
 */
data class MovieDetailsUiModel(
    val id: Int,
    val title: String,
    val posterUrl: String,
    val backdropUrl: String,
    val rating: String,         // e.g. "8.5 ⭐"
    val year: String,           // e.g. "2023"
    val runtime: String,        // e.g. "148 min" or ""
    val tagline: String,        // e.g. "\"Part of the journey is the end.\"" or ""
    val overview: String,
    val genres: List<String>    // e.g. ["Action", "Adventure"]
)

