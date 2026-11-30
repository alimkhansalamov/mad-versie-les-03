package com.example.mobileintro.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileintro.data.ProductsApi
import com.example.mobileintro.ui.state.ProductsUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class ProductsViewModel :
    ViewModel() {

    var uiState by mutableStateOf<ProductsUiState>(
        ProductsUiState.Loading
    )
        private set

    init {
        loadProducts()
    }

    fun loadProducts() {

        uiState =
            ProductsUiState.Loading

        viewModelScope.launch {

            try {
                val products =
                    ProductsApi
                        .getProducts()

                uiState =
                    ProductsUiState.Success(
                        products = products
                    )

            } catch (
                exception:
                CancellationException
            ) {
                throw exception

            } catch (
                exception: Exception
            ) {
                uiState =
                    ProductsUiState.Error(
                        message =
                            exception.message
                                ?: "Onbekende fout"
                    )
            }
        }
    }
}