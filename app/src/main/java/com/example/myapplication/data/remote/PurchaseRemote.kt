package com.example.myapplication.data.remote


import kotlinx.serialization.Serializable

@Serializable
data class CreatePurchaseRequest(
    val listingId: Int
)

@Serializable
data class Purchase(
    val listingId: Int,
    val soldAt: String,
    val sellerPhoneNumber: String? = null
)

@Serializable
data class MySalesResponse(
    val userId: Int,
    val total: Int,
    val results: List<Int>
)