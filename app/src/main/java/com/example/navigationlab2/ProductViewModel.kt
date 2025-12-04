package com.example.navigationlab2

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class ProductViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _categories = mutableStateOf(emptyList<Category>())
    val categories: State<List<Category>> = _categories

    init {
        loadCategories()
    }

    private fun loadCategories() {
        _categories.value = repository.getCategories()
    }
}
