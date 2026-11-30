package com.example.mobileintro.data

import com.example.mobileintro.model.Product

val sampleProducts = listOf(
    Product(
        id = 1,
        title = "Laptop",
        price = 999.0,
        inStock = true,
        description = "Development laptop",
        category = "Computers"
    ),
    Product(
        id = 2,
        title = "Phone",
        price = 699.0,
        inStock = false,
        description = "Modern smartphone",
        category = "Smartphone"
    ),
    Product(
        id = 3,
        title = "Headphones",
        price = 199.0,
        inStock = true,
        description = "Wireless headphones",
        category = "Audio"
    )
)