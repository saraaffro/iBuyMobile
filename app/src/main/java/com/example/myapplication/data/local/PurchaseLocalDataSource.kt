package com.example.myapplication.data.local

import android.util.Log

class PurchaseLocalDataSource(private val purchaseDao: PurchaseDao) {

    suspend fun savePurchase(purchase: PurchaseEntity) {
        Log.d("PURCHASELOCALDATASOURCE", "Salvataggio ricevuta nel DB: $purchase")
        purchaseDao.insertPurchase(purchase)
        Log.d("PURCHASELOCALDATASOURCE", "Ricevuta salvata")
    }

    suspend fun getPurchase(listingId: Int): PurchaseEntity? {
        Log.d("PURCHASELOCALDATASOURCE", "Ricerca ricevuta listingId=$listingId nel DB...")
        val item = purchaseDao.getPurchaseByListingId(listingId)
        Log.d("PURCHASELOCALDATASOURCE", "Risultato DB: $item")
        return item
    }
}