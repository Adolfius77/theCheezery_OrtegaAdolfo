package com.example.thecheezery.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.thecheezery.R
import com.example.thecheezery.data.database.AppDatabase
import com.example.thecheezery.data.database.repository.CheezeryRepository
import com.example.thecheezery.model.domain.Category
import com.example.thecheezery.model.domain.Product
import com.example.thecheezery.model.domain.data.ProductRepository
import com.example.thecheezery.navigation.Routes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class ProductsViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val category: Category = savedStateHandle.toRoute<Routes.Products>().category
        .let { name -> Category.entries.firstOrNull { it.name == name } }
        ?: Category.HOT_DRINKS

    val title: String = category.title

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    init {
        if (category == Category.COMBOS) {
            val database = AppDatabase.getInstance(application)
            val repository = CheezeryRepository(database)
            repository.getAllCombos().onEach { combos ->
                _products.value = combos.map { combo ->
                    Product(
                        name = combo.name,
                        price = combo.price,
                        image = R.drawable.grupo1,
                        description = "Combo especial de la casa"
                    )
                }
            }.launchIn(viewModelScope)
        } else {
            _products.value = ProductRepository.getProducts(category)
        }
    }
}
