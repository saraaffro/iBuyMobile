package com.example.myapplication.data.remote

import android.util.Log
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.Serializable
import io.ktor.client.statement.bodyAsText

@Serializable
data class RegisterResponse(
    val userId: Int,
    val sessionId: String
)

class UserRemoteDataSource {

    // POST /users
    suspend fun registerUser(): RegisterResponse? {
        val url = "${ApiClient.BASE_URL}/users"
        Log.d("USERDATASOURCE", "Invio richiesta POST a: $url")
        return try {
            val response = ApiClient.httpClient.post(url)

            if (response.status.value == 201) {
                val body: RegisterResponse = response.body()
                Log.d("USERDATASOURCE", "Successo! userId=${body.userId}, sessionId=${body.sessionId}")
                body
            } else {
                Log.d("USERDATASOURCE", "Errore HTTP registerUser: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.d("USERDATASOURCE","Errore di rete registerUser: ${e.message}")
            null
        }
    }

    // GET /users/me
    suspend fun getMyProfile(sessionId: String): UserProfile? {
        val url = "${ApiClient.BASE_URL}/users/me"
        Log.d("USERDATASOURCE", "GET $url")
        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
            }
            if (response.status.value == 200) {
                val body: UserProfile = response.body()
                Log.d("USERDATASOURCE", "getMyProfile OK: $body")
                body
            } else {
                Log.e("USERDATASOURCE", "Errore HTTP getMyProfile: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("USERDATASOURCE", "Errore di rete getMyProfile: ${e.message}")
            null
        }
    }

    // PATCH /users/me
    suspend fun updateMyProfile(sessionId: String, request: UpdateProfileRequest): UserProfile? {
        val url = "${ApiClient.BASE_URL}/users/me"
        Log.d("USERDATASOURCE", "PATCH $url con dati: $request")
        return try {
            val response = ApiClient.httpClient.patch(url) {
                header("x-session-id", sessionId)
                contentType(ContentType.Application.Json)
                setBody(request)
            }
            if (response.status.value == 200) {
                val body: UserProfile = response.body()
                Log.d("USERDATASOURCE", "updateMyProfile OK: $body")
                body
            } else {
                val errorBody = response.bodyAsText()
                Log.e("USERDATASOURCE", "Errore HTTP updateMyProfile: ${response.status.value} -> $errorBody")
                null
            }
        } catch (e: Exception) {
            Log.e("USERDATASOURCE", "Errore di rete updateMyProfile: ${e.message}")
            null
        }
    }

    // GET /users/{userId}
    suspend fun getPublicUser(sessionId: String, userId: Int): UserProfile? {
        val url = "${ApiClient.BASE_URL}/users/$userId"
        Log.d("USERDATASOURCE", "GET $url")
        return try {
            val response = ApiClient.httpClient.get(url) {
                header("x-session-id", sessionId)
            }
            if (response.status.value == 200) {
                val body: UserProfile = response.body()
                Log.d("USERDATASOURCE", "getPublicUser OK: id=${body.id}, nome=${body.firstName} ${body.lastName}")
                body
            } else {
                Log.e("USERDATASOURCE", "Errore HTTP getPublicUser: ${response.status.value}")
                null
            }
        } catch (e: Exception) {
            Log.e("USERDATASOURCE", "Errore di rete getPublicUser: ${e.message}")
            null
        }
    }
}