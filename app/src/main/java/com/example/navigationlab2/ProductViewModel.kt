package com.example.navigationlab2

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class ProductViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _categories = mutableStateOf(emptyList<Category>())
    val categories: State<List<Category>> = _categories

    private val _listItems = mutableStateOf(emptyList<ListItem>())
    val listItems: State<List<ListItem>> = _listItems

    init {
        loadCategories()
    }

    private fun loadCategories() {
        val categories = repository.getCategories()
        val promotions = repository.getPromotions()
        _categories.value = categories
        _listItems.value = buildListItems(categories, promotions)
    }

    private fun buildListItems(categories: List<Category>, promotions: List<Promotion>): List<ListItem> {
        val items = mutableListOf<ListItem>()

        promotions.forEach { promotion ->
            items.add(ListItem.PromotionItem(
                id = promotion.id + 10000,
                promotion = promotion
            ))
        }

        categories.forEach { category ->
            items.add(ListItem.CategoryHeader(
                id = category.id * 1000,
                category = category
            ))
            category.products.forEach { product ->
                items.add(ListItem.ProductItem(
                    id = product.id,
                    product = product,
                    categoryId = category.id
                ))
            }
        }
        return items
    }
}