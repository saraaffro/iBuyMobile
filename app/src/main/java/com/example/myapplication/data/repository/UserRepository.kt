package com.example.myapplication.data.repository

import android.util.Log
import com.example.myapplication.data.local.SessionLocalDataSource
import com.example.myapplication.data.remote.TermsRemoteDataSource
import com.example.myapplication.data.remote.UpdateProfileRequest
import com.example.myapplication.data.remote.UserProfile
import com.example.myapplication.data.remote.UserRemoteDataSource

class UserRepository(private val sessionLocalDataSource: SessionLocalDataSource,
                     private val userRemoteDataSource: UserRemoteDataSource,
                     private val termsRemoteDataSource: TermsRemoteDataSource
){
    // recupero il sessionId da DataStore; se non esiste ancora, registro l'utente e lo salvo
    suspend fun verifySession(): String? {
        val savedSid = sessionLocalDataSource.getSessionId()

        if (savedSid != null) {
            Log.d("USERREPOSITORY", "Sessione già presente in DataStore: $savedSid")
            return savedSid
        }

        Log.d("USERREPOSITORY", "Nessuna sessione salvata: registro un nuovo utente...")
        val registerResponse = userRemoteDataSource.registerUser()

        return if (registerResponse != null) {
            sessionLocalDataSource.saveSession(
                userId = registerResponse.userId,
                sessionId = registerResponse.sessionId
            )
            Log.d("USERREPOSITORY", "Nuova sessione creata e salvata: userId=${registerResponse.userId}")
            registerResponse.sessionId
        } else {
            Log.e("USERREPOSITORY", "Impossibile registrare l'utente")
            null
        }
    }

    suspend fun getMyUserId(): Int? {
        val savedId = sessionLocalDataSource.getUserId()
        if (savedId != null) return savedId

        verifySession()
        return sessionLocalDataSource.getUserId()
    }

    suspend fun getMyProfile(): UserProfile? {
        val sid = verifySession() ?: return null
        Log.d("USERREPOSITORY", "Richiedo il mio profilo...")
        return userRemoteDataSource.getMyProfile(sid)
    }

    suspend fun updateMyProfile(request: UpdateProfileRequest): UserProfile? {
        val sid = verifySession() ?: return null
        Log.d("USERREPOSITORY", "Aggiorno il mio profilo...")
        return userRemoteDataSource.updateMyProfile(sid, request)
    }

    suspend fun getPublicUser(userId: Int): UserProfile? {
        val sid = verifySession() ?: return null
        Log.d("USERREPOSITORY", "Richiedo profilo pubblico dell'utente $userId...")
        return userRemoteDataSource.getPublicUser(sid, userId)
    }

    suspend fun getBuyerTerms(lang: String = "IT"): String? {
        val sid = verifySession() ?: return null
        Log.d("USERREPOSITORY", "Richiedo condizioni acquirente ($lang)...")
        return termsRemoteDataSource.getBuyerTerms(sid, lang)
    }

    suspend fun getSellerTerms(lang: String = "IT"): String? {
        val sid = verifySession() ?: return null
        Log.d("USERREPOSITORY", "Richiedo condizioni venditore ($lang)...")
        return termsRemoteDataSource.getSellerTerms(sid, lang)
    }
}