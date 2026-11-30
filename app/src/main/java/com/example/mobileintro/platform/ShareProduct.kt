package com.example.mobileintro.platform

import android.content.Context
import android.content.Intent
import com.example.mobileintro.model.Product

fun shareProduct(
    context: Context,
    product: Product
) {
    val shareText =
        """
        ${product.title}
        €${product.price}

        ${product.description}
        """.trimIndent()

    val shareIntent =
        Intent(
            Intent.ACTION_SEND
        ).apply {

            type = "text/plain"

            putExtra(
                Intent.EXTRA_TEXT,
                shareText
            )
        }

    context.startActivity(
        Intent.createChooser(
            shareIntent,
            "Deel product"
        )
    )
}