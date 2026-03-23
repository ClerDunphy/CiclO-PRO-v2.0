package com.clara.ciclo.domain.usecase

import com.clara.ciclo.domain.model.Item
import com.clara.ciclo.domain.repository.ItemRepository
import com.clara.ciclo.core.utils.Result
import javax.inject.Inject

/**
 * Use case for retrieving all items.
 */
class GetItemsUseCase @Inject constructor(
    private val itemRepository: ItemRepository
) {
    suspend operator fun invoke(): Result<List<Item>> {
        return itemRepository.getItems()
    }
}
