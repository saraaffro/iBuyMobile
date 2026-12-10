package com.example.myapplication.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class TermsResponse(
    val text: String
)