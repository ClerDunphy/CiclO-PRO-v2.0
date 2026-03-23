package com.clara.ciclo.domain.model

/**
 * Domain model representing an item in the application.
 */
data class Item(
    val id: String = "",
    val title: String,
    val description: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val userId: String = ""
)
