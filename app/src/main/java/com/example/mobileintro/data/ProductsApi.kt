package com.example.mobileintro.data

import com.example.mobileintro.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL
import javax.net.ssl.HttpsURLConnection

object ProductsApi {

    private const val PRODUCTS_URL =
        "https://dummyjson.com/products?limit=10&select=id,title,price,stock,description,category"

    suspend fun getProducts(): List<Product> =
        withContext(Dispatchers.IO) {

            val connection =
                URL(PRODUCTS_URL)
                    .openConnection()
                        as HttpsURLConnection

            try {
                connection.requestMethod = "GET"
                connection.connectTimeout = 5_000
                connection.readTimeout = 5_000

                connection.setRequestProperty(
                    "Accept",
                    "application/json"
                )

                val responseCode =
                    connection.responseCode

                if (responseCode !in 200..299) {
                    throw IllegalStateException(
                        "HTTP-fout: $responseCode"
                    )
                }

                val response =
                    connection
                        .inputStream
                        .bufferedReader()
                        .use {
                            it.readText()
                        }

                parseProducts(response)

            } finally {
                connection.disconnect()
            }
        }

    private fun parseProducts(
        json: String
    ): List<Product> {

        val root =
            JSONObject(json)

        val productsArray =
            root.getJSONArray("products")

        return List(
            productsArray.length()
        ) { index ->

            val item =
                productsArray
                    .getJSONObject(index)

            Product(
                id = item.getInt("id"),

                title =
                    item.getString("title"),

                price =
                    item.getDouble("price"),

                inStock =
                    item.getInt("stock") > 0,

                description =
                    item.getString(
                        "description"
                    ),

                category =
                    item.getString(
                        "category"
                    )
            )
        }
    }
}