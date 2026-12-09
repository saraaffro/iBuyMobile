package com.example.myapplication.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class PaymentCardDto(
    val number: String,
    val cardholderName: String,
    val expirationMonth: Int,
    val expirationYear: Int,
    val securityCode: String? = null
)

@Serializable
data class ShippingAddressDto(
    val street: String,
    val postalCode: String,
    val city: String,
    val province: String,
    val country: String
)

@Serializable
data class UserProfile(
    val id: Int,
    val firstName: String? = null,
    val lastName: String? = null,
    val profilePicture: String? = null,
    val phoneNumber: String? = null,
    val payoutIban: String? = null,
    val paymentCard: PaymentCardDto? = null,
    val shippingAddress: ShippingAddressDto? = null,
    val buyerTermsAccepted: Boolean = false,
    val sellerTermsAccepted: Boolean = false
)

@Serializable
data class UpdateProfileRequest(
    val firstName: String? = null,
    val lastName: String? = null,
    val profilePicture: String? = null,
    val phoneNumber: String? = null,
    val payoutIban: String? = null,
    val paymentCard: PaymentCardDto? = null,
    val shippingAddress: ShippingAddressDto? = null,
    val buyerTermsAccepted: Boolean? = null,
    val sellerTermsAccepted: Boolean? = null
)