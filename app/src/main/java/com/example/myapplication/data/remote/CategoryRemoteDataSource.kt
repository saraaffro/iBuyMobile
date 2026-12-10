package com.example.myapplication.data.remote

import android.util.Log
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter

class CategoryRemoteDataSource {

    // GET /categories?lang=IT
    suspend fun getCategories(sessionId: String, lang: String = "IT"): List<Category>? {
        val url = "${ApiClient.BASE_URL}/categories"
        Log.d("CATEGORYREMOTEDATASOURCE", "GET $url?lang=$lang")

        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
                parameter("lang", lang)
            }

            if (response.status.value == 200) {
                val body: CategoriesResponse = response.body()
                Log.d("CATEGORYREMOTEDATASOURCE", "Categorie ricevute (${body.results.size}): ${body.results}")
                body.results
            } else {
                Log.e("CATEGORYREMOTEDATASOURCE", "Errore HTTP getCategories: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("CATEGORYREMOTEDATASOURCE", "Errore di rete getCategories: ${e.message}")
            null
        }
    }
}