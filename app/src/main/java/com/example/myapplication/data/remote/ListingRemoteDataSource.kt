package com.example.myapplication.data.remote


import android.util.Log
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.client.statement.bodyAsText
class ListingRemoteDataSource {

    // GET /listings
    suspend fun getListings(
        sessionId: String,
        beforeCreatedAt: String? = null,
        category: String? = null,
        text: String? = null,
        deliveryMethod: String? = null,
        maxDistanceKm: Double? = null,
        latitude: Double? = null,
        longitude: Double? = null
    ): ListingsPageResponse? {
        val url = "${ApiClient.BASE_URL}/listings"
        Log.d("LISTINGREMOTEDATASOURCE", "GET $url")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
                // aggiungo solo i parametri non nulli
                if (beforeCreatedAt != null) parameter("beforeCreatedAt", beforeCreatedAt)
                if (category != null) parameter("category", category)
                if (!text.isNullOrBlank()) parameter("text", text)
                if (deliveryMethod != null) parameter("deliveryMethod", deliveryMethod)
                if (maxDistanceKm != null) parameter("maxDistanceKm", maxDistanceKm)
                if (latitude != null) parameter("latitude", latitude)
                if (longitude != null) parameter("longitude", longitude)
            }

            if (response.status.value == 200) {
                val body: ListingsPageResponse = response.body()
                Log.d("LISTINGREMOTEDATASOURCE", "getListings OK: trovati ${body.results.size} ID -> ${body.results}")
                body
            } else {
                Log.e("LISTINGREMOTEDATASOURCE", "Errore HTTP getListings: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("LISTINGREMOTEDATASOURCE", "Errore di rete getListings: ${e.message}")
            null
        }
    }

    // GET /users/me/listings
    suspend fun getMyListings(sessionId: String): MyListingsResponse? {
        val url = "${ApiClient.BASE_URL}/users/me/listings"
        Log.d("LISTINGREMOTEDATASOURCE", "GET $url")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
            }

            if (response.status.value == 200) {
                val body: MyListingsResponse = response.body()
                Log.d("LISTINGREMOTEDATASOURCE", "getMyListings OK: total=${body.total}, ids=${body.results}")
                body
            } else {
                Log.e("LISTINGREMOTEDATASOURCE", "Errore HTTP getMyListings: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("LISTINGREMOTEDATASOURCE", "Errore di rete getMyListings: ${e.message}")
            null
        }
    }

    // GET /listings/{listingId}
    suspend fun getListingById(sessionId: String, listingId: Int): Listing? {
        val url = "${ApiClient.BASE_URL}/listings/$listingId"
        Log.d("LISTINGREMOTEDATASOURCE", "GET $url")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
            }

            if (response.status.value == 200) {
                val rawJson = response.bodyAsText()
                Log.d("LISTINGREMOTEDATASOURCE", "JSON grezzo listing $listingId: $rawJson")
                val body: Listing = response.body()
                Log.d("LISTINGREMOTEDATASOURCE", "Delivery parsata: ${body.delivery}")
                body
            } else {
                Log.e("LISTINGREMOTEDATASOURCE", "Errore HTTP getListingById: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("LISTINGREMOTEDATASOURCE", "Errore di rete getListingById: ${e.message}")
            null
        }
    }

    // POST /listings
    suspend fun createListing(sessionId: String, request: CreateListingRequest): Listing? {
        val url = "${ApiClient.BASE_URL}/listings"
        Log.d("LISTINGREMOTEDATASOURCE", "POST $url -> title=${request.title}")

        return try {
            val response = ApiClient.httpClient.post(url) {
                header("x-session-id", sessionId)
                contentType(ContentType.Application.Json)
                setBody(request)
            }

            if (response.status.value == 201) {
                val body: Listing = response.body()
                Log.d("LISTINGREMOTEDATASOURCE", "createListing OK: creato id=${body.id}")
                body
            } else {
                val errorBody = response.bodyAsText()
                Log.e("LISTINGREMOTEDATASOURCE", "Errore HTTP createListing: ${response.status.value} -> $errorBody")
                null
            }
        } catch (e: Exception) {
            Log.e("LISTINGREMOTEDATASOURCE", "Errore di rete createListing: ${e.message}")
            null
        }
    }

    // DELETE /listings/{listingId}
    suspend fun withdrawListing(sessionId: String, listingId: Int): Boolean {
        val url = "${ApiClient.BASE_URL}/listings/$listingId"
        Log.d("LISTINGREMOTEDATASOURCE", "DELETE $url")

        return try {
            val response = ApiClient.httpClient.delete(url) {
                header("x-session-id", sessionId)
            }

            if (response.status.value == 204) {
                Log.d("LISTINGREMOTEDATASOURCE", "withdrawListing OK: prodotto $listingId ritirato")
                true
            } else {
                Log.e("LISTINGREMOTEDATASOURCE", "Errore HTTP withdrawListing: ${response.status.value}")
                false
            }
        } catch (e: Exception) {
            Log.e("LISTINGREMOTEDATASOURCE", "Errore di rete withdrawListing: ${e.message}")
            false
        }
    }
}