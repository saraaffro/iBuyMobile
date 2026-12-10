package com.example.myapplication.data.remote

import android.util.Log
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter

class TermsRemoteDataSource {

    // GET /terms/buyer?lang=IT
    suspend fun getBuyerTerms(sessionId: String, lang: String = "IT"): String? {
        val url = "${ApiClient.BASE_URL}/terms/buyer"
        Log.d("TERMSREMOTEDATASOURCE", "GET $url?lang=$lang")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
                parameter("lang", lang)
            }

            if (response.status.value == 200) {
                val body: TermsResponse = response.body()
                Log.d("TERMSREMOTEDATASOURCE", "getBuyerTerms OK: ${body.text}")
                body.text
            } else {
                Log.e("TERMSREMOTEDATASOURCE", "Errore HTTP getBuyerTerms: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("TERMSREMOTEDATASOURCE", "Errore di rete getBuyerTerms: ${e.message}")
            null
        }
    }

    // GET /terms/seller?lang=IT
    suspend fun getSellerTerms(sessionId: String, lang: String = "IT"): String? {
        val url = "${ApiClient.BASE_URL}/terms/seller"
        Log.d("TERMSREMOTEDATASOURCE", "GET $url?lang=$lang")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
                parameter("lang", lang)
            }

            if (response.status.value == 200) {
                val body: TermsResponse = response.body()
                Log.d("TERMSREMOTEDATASOURCE", "getSellerTerms OK: ${body.text}")
                body.text
            } else {
                Log.e("TERMSREMOTEDATASOURCE", "Errore HTTP getSellerTerms: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("TERMSREMOTEDATASOURCE", "Errore di rete getSellerTerms: ${e.message}")
            null
        }
    }
}