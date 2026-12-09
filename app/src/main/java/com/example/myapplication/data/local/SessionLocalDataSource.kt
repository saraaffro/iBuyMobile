package com.example.myapplication.data.local

import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first


val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SessionLocalDataSource(private val dataStore: DataStore<Preferences>) {

    // chiavi tipizzate per leggere e scrivere nel DataStore
    private companion object {
        val USER_ID_KEY = intPreferencesKey("user_id")
        val SESSION_ID_KEY = stringPreferencesKey("session_id")
    }

    // salva userId e sessionId in locale
    suspend fun saveSession(userId: Int, sessionId: String) {
        Log.d("SESSIONLOCALDATASOURCE", "Salvataggio sessione: userId=$userId, sessionId=$sessionId")
        dataStore.edit { preferences ->
            preferences[USER_ID_KEY] = userId
            preferences[SESSION_ID_KEY] = sessionId
        }
        Log.d("SESSIONLOCALDATASOURCE", "Sessione salvata correttamente")
    }

    // legge il sessionId salvato (null se non esiste ancora)
    suspend fun getSessionId(): String? {
        val prefs = dataStore.data.first()
        val sid = prefs[SESSION_ID_KEY]
        Log.d("SESSIONLOCALDATASOURCE", "Lettura sessionId: $sid")
        return sid
    }

    // legge lo userId salvato (null se non esiste ancora)
    suspend fun getUserId(): Int? {
        val prefs = dataStore.data.first()
        val uid = prefs[USER_ID_KEY]
        Log.d("SESSIONLOCALDATASOURCE", "Lettura userId: $uid")
        return uid
    }
}