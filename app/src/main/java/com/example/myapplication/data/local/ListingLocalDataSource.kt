package com.example.myapplication.data.local


import android.util.Log

class ListingLocalDataSource(private val listingDao: ListingDao) {


    suspend fun saveListing(listing: ListingEntity) {
        Log.d("LISTINGLOCALDATASOURCE", "Salvataggio prodotto nel DB: id=${listing.id}, title=${listing.title}")
        listingDao.insertListing(listing)
        Log.d("LISTINGLOCALDATASOURCE", "Prodotto salvato")
    }

    suspend fun getListing(id: Int): ListingEntity? {
        Log.d("LISTINGLOCALDATASOURCE", "Ricerca prodotto id=$id nel DB...")
        val item = listingDao.getListingById(id)
        Log.d("LISTINGLOCALDATASOURCE", "Risultato DB: ${item?.title}")
        return item
    }

    suspend fun deleteListing(id: Int) {
        Log.d("LISTINGLOCALDATASOURCE", "Eliminazione prodotto id=$id dal DB...")
        listingDao.deleteListingById(id)
        Log.d("LISTINGLOCALDATASOURCE", "Prodotto eliminato")
    }
}