package com.example.myapplication.view


import com.example.myapplication.data.local.ListingEntity

val fakeListings = listOf(
    ListingEntity(
        id = 1,
        sellerId = 10,
        category = "Elettronica",
        title = "Cuffie Bluetooth Noise Cancelling",
        description = "Usate pochissimo, con custodia originale e cavo USB-C.",
        price = 89.90,
        image = "",
        deliveryMethod = "mail",
        deliveryLatitude = null,
        deliveryLongitude = null,
        createdAt = "2026-12-10T10:00:00Z"
    ),
    ListingEntity(
        id = 2,
        sellerId = 12,
        category = "Sport",
        title = "Bici da città vintage telaio in acciaio",
        description = "Taglia M, freni appena revisionati. Ritiro in zona Città Studi.",
        price = 145.00,
        image = "",
        deliveryMethod = "pickup",
        deliveryLatitude = 45.478,
        deliveryLongitude = 9.227,
        createdAt = "2026-12-11T15:30:00Z"
    ),
    ListingEntity(
        id = 3,
        sellerId = 15,
        category = "Libri",
        title = "Manuale di Kotlin e Android",
        description = "Come nuovo, nessuna sottolineatura.",
        price = 24.50,
        image = "",
        deliveryMethod = "mail",
        deliveryLatitude = null,
        deliveryLongitude = null,
        createdAt = "2026-12-12T09:15:00Z"
    )
)