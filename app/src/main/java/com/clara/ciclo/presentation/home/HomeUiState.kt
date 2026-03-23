package com.clara.ciclo.presentation.home

import com.clara.ciclo.domain.model.Item

/**
 * UI state for the Home screen.
 */
data class HomeUiState(
    val isLoading: Boolean = false,
    val items: List<Item> = emptyList(),
    val errorMessage: String? = null
)
