package com.example.myapplication.model

data class Purchase(
    val userId: Int,
    val total: Int,
    val results: List<Int>
)