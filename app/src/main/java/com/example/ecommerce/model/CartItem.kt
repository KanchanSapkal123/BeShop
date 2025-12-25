package com.example.ecommerce.model

data class CartItem(
    val image: Int,
    val title: String,
    val price: Int,
    val oldPrice: Int,
    var qty: Int = 1
)
