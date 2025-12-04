package com.example.navigationlab2

data class Category(
    val id: Int,
    val name: String,
    val icon: String,
    val products: List<Product>
)