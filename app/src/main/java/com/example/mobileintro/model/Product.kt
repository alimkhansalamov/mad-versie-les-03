package com.example.mobileintro.model

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val inStock: Boolean,
    val description: String,
    val category: String
)