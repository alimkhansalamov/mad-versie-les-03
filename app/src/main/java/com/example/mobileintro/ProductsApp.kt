package com.example.mobileintro

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.mobileintro.navigation.AboutRoute
import com.example.mobileintro.navigation.ProductDetailRoute
import com.example.mobileintro.navigation.ProductListRoute
import com.example.mobileintro.platform.shareProduct
import com.example.mobileintro.ui.screens.AboutScreen
import com.example.mobileintro.ui.screens.ErrorScreen
import com.example.mobileintro.ui.screens.LoadingScreen
import com.example.mobileintro.ui.screens.ProductDetailScreen
import com.example.mobileintro.ui.screens.ProductsScreen
import com.example.mobileintro.ui.state.ProductsUiState
import com.example.mobileintro.ui.viewmodel.ProductsViewModel

@Composable
fun ProductsApp(
    productsViewModel:
    ProductsViewModel = viewModel()
) {

    val context =
        LocalContext.current

    val uiState =
        productsViewModel.uiState

    val backStack = remember {
        mutableStateListOf<Any>(
            ProductListRoute
        )
    }

    var favoriteIds by remember {
        mutableStateOf(
            setOf<Int>()
        )
    }

    fun toggleFavorite(
        productId: Int
    ) {
        favoriteIds =
            if (
                productId in favoriteIds
            ) {
                favoriteIds - productId
            } else {
                favoriteIds + productId
            }
    }

    when (
        val state = uiState
    ) {

        ProductsUiState.Loading -> {
            LoadingScreen()
        }

        is ProductsUiState.Error -> {
            ErrorScreen(
                message =
                    state.message,

                onRetry =
                    productsViewModel::
                    loadProducts
            )
        }

        is ProductsUiState.Success -> {

            val products =
                state.products

            NavDisplay(
                backStack = backStack,

                onBack = {
                    if (
                        backStack.size > 1
                    ) {
                        backStack
                            .removeLastOrNull()
                    }
                },

                entryProvider = { key ->

                    when (key) {

                        ProductListRoute ->
                            NavEntry(key) {

                                ProductsScreen(
                                    products =
                                        products,

                                    favoriteIds =
                                        favoriteIds,

                                    onFavoriteClick =
                                        { productId ->

                                            toggleFavorite(
                                                productId
                                            )
                                        },

                                    onProductClick =
                                        { product ->

                                            backStack.add(
                                                ProductDetailRoute(
                                                    productId =
                                                        product.id
                                                )
                                            )
                                        },

                                    onAboutClick = {
                                        backStack.add(
                                            AboutRoute
                                        )
                                    }
                                )
                            }

                        is ProductDetailRoute ->
                            NavEntry(key) {

                                val product =
                                    products
                                        .firstOrNull {
                                            it.id ==
                                                    key.productId
                                        }

                                ProductDetailScreen(
                                    product =
                                        product,

                                    isFavorite =
                                        key.productId in
                                                favoriteIds,

                                    onFavoriteClick = {
                                        toggleFavorite(
                                            key.productId
                                        )
                                    },

                                    onShareClick = {
                                        product?.let {
                                            shareProduct(
                                                context =
                                                    context,

                                                product =
                                                    it
                                            )
                                        }
                                    },

                                    onBack = {
                                        backStack
                                            .removeLastOrNull()
                                    }
                                )
                            }

                        AboutRoute ->
                            NavEntry(key) {

                                AboutScreen(
                                    onBack = {
                                        backStack
                                            .removeLastOrNull()
                                    }
                                )
                            }

                        else ->
                            NavEntry(Unit) {
                                Text(
                                    text =
                                        "Onbekende bestemming"
                                )
                            }
                    }
                }
            )
        }
    }
}