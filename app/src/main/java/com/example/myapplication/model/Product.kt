package com.example.myapplication.model

enum class DeliveryMethod { MAIL, HAND }

data class Product(
    val id: Int,
    val title: String,
    val description: String?,
    val price: Double,
    val category: String,
    val image: String,
    val deliveryMethod: DeliveryMethod,
    val latitude: Double?,
    val longitude: Double?,
    val createdAt: String,
    val sellerId: Int,
    val sellerFullName: String,
    val sellerImage: String?,
    val isMine: Boolean
)

