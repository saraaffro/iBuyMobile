package com.example.myapplication.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: String,
    val name: String
)

@Serializable
data class CategoriesResponse(
    val results: List<Category>
)