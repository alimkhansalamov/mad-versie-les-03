package com.example.mobileintro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileintro.model.Product

//@Composable
//fun ProductDetailScreen(
//    product: Product?,
//    isFavorite: Boolean,
//    onFavoriteClick: () -> Unit,
//    onBack: () -> Unit
//) {
//    Column(
//        modifier = Modifier.padding(24.dp),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//
//        OutlinedButton(
//            onClick = onBack
//        ) {
//            Text("Terug")
//        }
//
//        if (product == null) {
//            Text(
//                text = "Product niet gevonden",
//                style = MaterialTheme.typography.headlineSmall
//            )
//
//            return@Column
//        }
//
//        Text(
//            text = product.title,
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Text(
//            text = product.category,
//            style = MaterialTheme.typography.labelLarge,
//            color = MaterialTheme.colorScheme.primary
//        )
//
//        Spacer(
//            modifier = Modifier.height(8.dp)
//        )
//
//        Text(
//            text = "€${product.price}",
//            style = MaterialTheme.typography.headlineSmall
//        )
//
//        Text(
//            text = if (product.inStock) {
//                "Beschikbaar"
//            } else {
//                "Niet beschikbaar"
//            },
//            color = if (product.inStock) {
//                MaterialTheme.colorScheme.primary
//            } else {
//                MaterialTheme.colorScheme.error
//            }
//        )
//
//        Spacer(
//            modifier = Modifier.height(8.dp)
//        )
//
//        Text(
//            text = "Beschrijving",
//            style = MaterialTheme.typography.titleMedium
//        )
//
//        Text(
//            text = product.description,
//            style = MaterialTheme.typography.bodyLarge
//        )
//
//        Spacer(
//            modifier = Modifier.height(8.dp)
//        )
//
//        Row(
//            modifier = Modifier.fillMaxWidth(),
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            Text(
//                text = if (isFavorite) {
//                    "Favoriet"
//                } else {
//                    "Geen favoriet"
//                }
//            )
//
//            Button(
//                onClick = onFavoriteClick
//            ) {
//                Text(
//                    text = if (isFavorite) {
//                        "Verwijder favoriet"
//                    } else {
//                        "Voeg toe aan favorieten"
//                    }
//                )
//            }
//        }
//    }
//}


@Composable
fun ProductDetailScreen(
    product: Product?,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (product == null) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Product niet gevonden"
            )

            Button(
                onClick = onBack
            ) {
                Text("Terug")
            }
        }

        return
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = product.title,
            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Text(
            text = product.category
        )

        Text(
            text = "€${product.price}",
            style =
                MaterialTheme
                    .typography
                    .titleLarge
        )

        Text(
            text =
                if (product.inStock) {
                    "Beschikbaar"
                } else {
                    "Niet beschikbaar"
                }
        )

        Text(
            text = product.description
        )

        Text(
            text =
                if (isFavorite) {
                    "Favoriet"
                } else {
                    "Geen favoriet"
                }
        )

        Button(
            onClick =
                onFavoriteClick
        ) {
            Text(
                text =
                    if (isFavorite) {
                        "Verwijder favoriet"
                    } else {
                        "Voeg toe aan favorieten"
                    }
            )
        }

        Button(
            onClick = onBack
        ) {
            Text("Terug")
        }
    }
}