package com.clara.ciclo.domain.repository

import com.clara.ciclo.domain.model.Item
import com.clara.ciclo.core.utils.Result

/**
 * Repository interface for Item CRUD operations.
 * Implementations should connect to the data source (Supabase Postgrest).
 */
interface ItemRepository {
    suspend fun getItems(): Result<List<Item>>
    suspend fun getItemById(id: String): Result<Item>
    suspend fun createItem(item: Item): Result<Item>
    suspend fun updateItem(item: Item): Result<Item>
    suspend fun deleteItem(id: String): Result<Unit>
}
