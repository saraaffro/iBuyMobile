package com.example.myapplication.data.remote

import kotlinx.serialization.Serializable

// coordinate solo per ritiro a mano
@Serializable
data class PickupCoordinates(
    val latitude: Double,
    val longitude: Double
)

@Serializable
data class Delivery(
    val method: String,
    val pickup: PickupCoordinates? = null
)

@Serializable
data class Listing(
    val id: Int,
    val sellerId: Int,
    val category: String,
    val title: String,
    val description: String? = null,
    val price: Double,
    val image: String,
    val delivery: Delivery,
    val createdAt: String
)

@Serializable
data class CreateListingRequest(
    val category: String,
    val title: String,
    val description: String? = null,
    val price: Double,
    val image: String,
    val delivery: Delivery
)

@Serializable
data class ListingsPageResponse(
    val limit: Int,
    val nextBeforeCreatedAt: String? = null,
    val results: List<Int>
)

@Serializable
data class MyListingsResponse(
    val userId: Int,
    val total: Int,
    val results: List<Int>
)