package com.example.mobileintro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileintro.model.Product
import com.example.mobileintro.ui.components.ProductCard

@Composable
fun ProductsScreen(
    products: List<Product>,
    favoriteIds: Set<Int>,
    onFavoriteClick: (Int) -> Unit,
    onProductClick: (Product) -> Unit,
    onAboutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Products",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Favorieten: ${favoriteIds.size}",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(
                top = 4.dp,
                bottom = 12.dp
            )
        )

        Button(
            onClick = onAboutClick,
            modifier = Modifier.padding(
                bottom = 16.dp
            )
        ) {
            Text("Over deze app")
        }

        LazyColumn(
            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = products,
                key = { product ->
                    product.id
                }
            ) { product ->

                ProductCard(
                    product = product,

                    isFavorite =
                        product.id in favoriteIds,

                    onFavoriteClick = {
                        onFavoriteClick(
                            product.id
                        )
                    },

                    onProductClick = {
                        onProductClick(
                            product
                        )
                    }
                )
            }
        }
    }
}