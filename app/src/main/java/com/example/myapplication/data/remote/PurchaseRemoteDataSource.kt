package com.example.myapplication.data.remote

import android.util.Log
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class PurchaseRemoteDataSource {

    // POST /purchases
    suspend fun buyListing(sessionId: String, listingId: Int): Purchase? {
        val url = "${ApiClient.BASE_URL}/purchases"
        Log.d("PURCHASEREMOTEDATASOURCE", "POST $url -> listingId=$listingId")

        return try {
            val response = ApiClient.httpClient.post(url) {
                header("x-session-id", sessionId)
                contentType(ContentType.Application.Json)
                setBody(CreatePurchaseRequest(listingId = listingId))
            }

            if (response.status.value == 201 || response.status.value == 200) {
                val body: Purchase = response.body()
                Log.d("PURCHASEREMOTEDATASOURCE", "buyListing OK (${response.status.value}): $body")
                body
            } else {
                Log.e("PURCHASEREMOTEDATASOURCE", "Errore HTTP buyListing: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("PURCHASEREMOTEDATASOURCE", "Errore di rete buyListing: ${e.message}")
            null
        }
    }

    // GET /purchases/sales
    suspend fun getMySales(sessionId: String): MySalesResponse? {
        val url = "${ApiClient.BASE_URL}/purchases/sales"
        Log.d("PURCHASEREMOTEDATASOURCE", "GET $url")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
            }

            if (response.status.value == 200) {
                val body: MySalesResponse = response.body()
                Log.d("PURCHASEREMOTEDATASOURCE", "getMySales OK: total=${body.total}, ids=${body.results}")
                body
            } else {
                Log.e("PURCHASEREMOTEDATASOURCE", "Errore HTTP getMySales: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("PURCHASEREMOTEDATASOURCE", "Errore di rete getMySales: ${e.message}")
            null
        }
    }

    // 3. GET /purchases/{listingId}
    suspend fun getPurchaseReceipt(sessionId: String, listingId: Int): Purchase? {
        val url = "${ApiClient.BASE_URL}/purchases/$listingId"
        Log.d("PURCHASEREMOTEDATASOURCE", "GET $url")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
            }

            if (response.status.value == 200) {
                val body: Purchase = response.body()
                Log.d("PURCHASEREMOTEDATASOURCE", "getPurchaseReceipt OK: $body")
                body
            } else {
                Log.e("PURCHASEREMOTEDATASOURCE", "Errore HTTP getPurchaseReceipt: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("PURCHASEREMOTEDATASOURCE", "Errore di rete getPurchaseReceipt: ${e.message}")
            null
        }
    }
}