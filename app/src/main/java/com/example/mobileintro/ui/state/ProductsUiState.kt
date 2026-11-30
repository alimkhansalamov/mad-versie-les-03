package com.example.mobileintro.ui.state

import com.example.mobileintro.model.Product

sealed interface ProductsUiState {

    data object Loading :
        ProductsUiState

    data class Success(
        val products: List<Product>
    ) : ProductsUiState

    data class Error(
        val message: String
    ) : ProductsUiState
}