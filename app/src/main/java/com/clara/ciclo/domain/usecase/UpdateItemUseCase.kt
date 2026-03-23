package com.clara.ciclo.domain.usecase

import com.clara.ciclo.domain.model.Item
import com.clara.ciclo.domain.repository.ItemRepository
import com.clara.ciclo.core.utils.Result
import javax.inject.Inject

/**
 * Use case for updating an existing item.
 */
class UpdateItemUseCase @Inject constructor(
    private val itemRepository: ItemRepository
) {
    suspend operator fun invoke(item: Item): Result<Item> {
        return itemRepository.updateItem(item)
    }
}
