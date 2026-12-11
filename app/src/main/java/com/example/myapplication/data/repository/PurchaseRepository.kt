package com.example.myapplication.data.repository

import android.util.Log
import com.example.myapplication.data.local.SessionLocalDataSource
import com.example.myapplication.data.remote.Purchase
import com.example.myapplication.data.remote.PurchaseRemoteDataSource

// Repository dedicato ad acquisti, vendite e ricevute (solo rete, nessuna cache Room)
class PurchaseRepository(
    private val sessionLocalDataSource: SessionLocalDataSource,
    private val purchaseRemoteDataSource: PurchaseRemoteDataSource
) {

    suspend fun buyListing(listingId: Int): Purchase? {
        val sid = sessionLocalDataSource.getSessionId()
        if (sid.isNullOrBlank()) {
            Log.e("PURCHASEREPOSITORY", "Nessun sessionId trovato: impossibile completare l'acquisto")
            return null
        }

        Log.d("PURCHASEREPOSITORY", "Invio richiesta acquisto per prodotto id=$listingId...")
        return purchaseRemoteDataSource.buyListing(sessionId = sid, listingId = listingId)
    }

    // recupero la lista degli ID dei miei prodotti venduti
    suspend fun getMySoldListingIds(): List<Int> {
        val sid = sessionLocalDataSource.getSessionId()
        if (sid.isNullOrBlank()) {
            Log.e("PURCHASEREPOSITORY", "Nessun sessionId trovato: impossibile caricare le vendite")
            return emptyList()
        }

        Log.d("PURCHASEREPOSITORY", "Richiedo lista ID dei miei prodotti venduti...")
        val response = purchaseRemoteDataSource.getMySales(sessionId = sid)
        return response?.results ?: emptyList()
    }

    // recupero la ricevuta di vendita: per mostrare la data di vendita nella schermata "I miei prodotti"
    suspend fun getPurchaseReceipt(listingId: Int): Purchase? {
        val sid = sessionLocalDataSource.getSessionId()
        if (sid.isNullOrBlank()) {
            Log.e("PURCHASEREPOSITORY", "Nessun sessionId trovato: impossibile leggere la ricevuta")
            return null
        }

        Log.d("PURCHASEREPOSITORY", "Richiedo ricevuta per prodotto id=$listingId...")
        return purchaseRemoteDataSource.getPurchaseReceipt(sessionId = sid, listingId = listingId)
    }
}

