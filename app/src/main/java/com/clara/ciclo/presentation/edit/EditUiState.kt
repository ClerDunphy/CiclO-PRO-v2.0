package com.clara.ciclo.presentation.edit

/**
 * UI state for the Edit screen.
 */
data class EditUiState(
    val isLoading: Boolean = false,
    val title: String = "",
    val description: String = "",
    val isSaved: Boolean = false,
    val errorMessage: String? = null,
    val isEditMode: Boolean = false
)
