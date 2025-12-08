package com.example.navigationlab2

sealed class ListItem {
    abstract val id: Int

    data class CategoryHeader(
        override val id: Int,
        val category: Category
    ) : ListItem()

    data class ProductItem(
        override val id: Int,
        val product: Product,
        val categoryId: Int
    ) : ListItem()

    data class PromotionItem(
        override val id: Int,
        val promotion: Promotion
    ) : ListItem()
}