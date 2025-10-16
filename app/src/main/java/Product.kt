package com.samarth.powertools.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val partyCode: String
) : Parcelable

@Parcelize
data class Product(
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val subcategory: String,
    val brand: String,
    val originalPrice: Double,
    val discountedPrice: Double,
    val imageUrl: String,
    val isFastDelivery: Boolean = false,
    val hasOffer: Boolean = false
) : Parcelable {
    val discountPercentage: Int
        get() = if (originalPrice > 0) {
            (((originalPrice - discountedPrice) / originalPrice) * 100).toInt()
        } else 0
}

@Parcelize
data class Category(
    val id: String,
    val name: String,
    val imageRes: Int,
    val subcategories: List<String> = emptyList()
) : Parcelable

@Parcelize
data class CartItem(
    val product: Product,
    var quantity: Int = 1
) : Parcelable {
    val totalPrice: Double
        get() = product.discountedPrice * quantity
}

@Parcelize
data class Order(
    val id: String,
    val userId: String,
    val items: List<CartItem>,
    val totalAmount: Double,
    val orderDate: Long,
    val status: OrderStatus,
    val deliveryAddress: String
) : Parcelable

enum class OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}