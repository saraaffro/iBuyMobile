package com.example.myapplication.model

data class UserProfile(
    val id: Int,
    val firstName: String?,
    val lastName: String?,
    val profilePicture: String?,
    val payoutIban: String?,
    val paymentCard: CreditCard?,
    val shippingAddress: ShippingAddress?,
    val sellerTermsAccepted: Boolean,
    val buyerTermsAccepted: Boolean
)

data class CreditCard(
    val number: String,
    val cardholderName: String,
    val expirationMonth: Int,
    val expirationYear: Int
)

data class ShippingAddress(
    val street: String,
    val postalCode: String,
    val city: String,
    val province: String,
    val country: String
)