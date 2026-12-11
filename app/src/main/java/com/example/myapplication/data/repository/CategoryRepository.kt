package com.example.myapplication.data.repository

import android.util.Log
import com.example.myapplication.data.local.SessionLocalDataSource
import com.example.myapplication.data.remote.Category
import com.example.myapplication.data.remote.CategoryRemoteDataSource

class CategoryRepository(
    private val sessionLocalDataSource: SessionLocalDataSource,
    private val categoryRemoteDataSource: CategoryRemoteDataSource
) {

    suspend fun getCategories(lang: String = "IT"): List<Category> {
        val sid = sessionLocalDataSource.getSessionId()
        if (sid == null) {
            Log.e("CATEGORYREPOSITORY", "Nessun sessionId trovato in DataStore: impossibile caricare le categorie")
            return emptyList()
        }

        Log.d("CATEGORYREPOSITORY", "Richiedo categorie dal server (lang=$lang)...")
        val categories = categoryRemoteDataSource.getCategories(sessionId = sid, lang = lang)

        return if (categories != null) {
            Log.d("CATEGORYREPOSITORY", "Categorie caricate correttamente: ${categories.size}")
            categories
        } else {
            Log.e("CATEGORYREPOSITORY", "Errore nel caricamento delle categorie")
            emptyList()
        }
    }
}