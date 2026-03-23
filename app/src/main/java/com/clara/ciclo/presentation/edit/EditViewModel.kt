package com.clara.ciclo.presentation.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clara.ciclo.core.utils.ErrorMapper
import com.clara.ciclo.core.utils.Result
import com.clara.ciclo.domain.model.Item
import com.clara.ciclo.domain.usecase.CreateItemUseCase
import com.clara.ciclo.domain.usecase.UpdateItemUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditViewModel @Inject constructor(
    private val createItemUseCase: CreateItemUseCase,
    private val updateItemUseCase: UpdateItemUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val itemId: String? = savedStateHandle["itemId"]

    private val _uiState = MutableStateFlow(
        EditUiState(isEditMode = itemId != null)
    )
    val uiState: StateFlow<EditUiState> = _uiState.asStateFlow()

    init {
        if (itemId != null) {
            loadItem(itemId)
        }
    }

    private fun loadItem(id: String) {
        // TODO: Load existing item data for editing
        _uiState.value = _uiState.value.copy(isLoading = false)
    }

    fun onTitleChanged(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }

    fun onDescriptionChanged(description: String) {
        _uiState.value = _uiState.value.copy(description = description)
    }

    fun onSave() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            val item = Item(
                id = itemId ?: "",
                title = _uiState.value.title,
                description = _uiState.value.description
            )

            val result = if (_uiState.value.isEditMode) {
                updateItemUseCase(item)
            } else {
                createItemUseCase(item)
            }

            when (result) {
                is Result.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSaved = true
                    )
                }
                is Result.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = ErrorMapper.mapToMessage(result.exception)
                    )
                }
                is Result.Loading -> { /* handled above */ }
            }
        }
    }
}
