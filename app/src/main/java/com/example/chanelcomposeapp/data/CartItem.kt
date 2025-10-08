// In data/CartItem.kt
package com.example.chanelcomposeapp.data

data class CartItem(
    val product: Product,
    var quantity: Int
)

data class Sample(
    val id: Int,
    val name: String,
    val description: String,
    val imageRes: Int
)