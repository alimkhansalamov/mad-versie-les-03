

package com.example.mobileintro.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.mobileintro.model.Product


@Composable
fun ProductCard(
    product: Product,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onProductClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                onProductClick()
            }
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = product.title,
                style =
                    MaterialTheme.typography.titleLarge
            )

            Row(
                modifier =
                    Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {
                Text(
                    text = product.category
                )

                Text(
                    text = "€${product.price}",
                    style =
                        MaterialTheme.typography.titleMedium
                )
            }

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
                onClick = onFavoriteClick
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
        }
    }
}

