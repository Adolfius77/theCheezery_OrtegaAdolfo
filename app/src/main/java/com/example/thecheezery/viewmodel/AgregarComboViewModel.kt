package com.example.thecheezery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thecheezery.data.database.entity.ComboEntity
import com.example.thecheezery.data.database.repository.CheezeryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AgregarComboUiState(
    val name: String = "",
    val price: String = "",
    val nameError: String? = null,
    val priceError: String? = null,
    val isSaved: Boolean = false
)

class AgregarComboViewModel(
    private val repository: CheezeryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AgregarComboUiState())
    val uiState: StateFlow<AgregarComboUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name, nameError = null) }
    }

    fun onPriceChange(price: String) {
        _uiState.update { it.copy(price = price, priceError = null) }
    }

    fun saveCombo() {
        val state = _uiState.value

        val nameError = if (state.name.isBlank()) "El nombre es obligatorio" else null
        val priceFloat = state.price.toFloatOrNull()
        val priceError = when {
            state.price.isBlank() -> "El precio es obligatorio"
            priceFloat == null -> "Precio inválido"
            else -> null
        }

        if (nameError != null || priceError != null) {
            _uiState.update { it.copy(nameError = nameError, priceError = priceError) }
            return
        }

        viewModelScope.launch {
            val combo = ComboEntity(
                name = state.name.trim(),
                price = priceFloat ?: 0f
            )
            repository.insertCombo(combo)
            _uiState.update { it.copy(isSaved = true) }
        }
    }
}
