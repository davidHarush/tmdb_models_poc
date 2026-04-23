package com.d.h.ui.model

/**
 * UI-ready representation of a movie item in a list.
 * Pre-formatted strings only — the Composable layer does zero data logic.
 */
data class MovieUiModel(
    val id: Int,
    val title: String,
    val posterUrl: String,
    val rating: String,     // e.g. "8.5 ⭐"
    val year: String,       // e.g. "2023"
    val overview: String
)

