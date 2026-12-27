package com.example.myapplication.data.repository

import android.util.Log
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.data.local.ListingLocalDataSource
import com.example.myapplication.data.local.SessionLocalDataSource
import com.example.myapplication.data.remote.CreateListingRequest
import com.example.myapplication.data.remote.Listing
import com.example.myapplication.data.remote.ListingRemoteDataSource
import com.example.myapplication.data.remote.ListingsPageResponse

// restituito dalla vetrina: unisce i prodotti risolti e il cursore per la paginazione
data class ListingsFeedResult(
    val items: List<ListingEntity>,
    val nextBeforeCreatedAt: String?
)

class ListingRepository(
    private val sessionLocalDataSource: SessionLocalDataSource,
    private val listingRemoteDataSource: ListingRemoteDataSource,
    private val listingLocalDataSource: ListingLocalDataSource
) {

    // converto la classe di rete nella Entity di Room per uniformare il tipo di ritorno
    private fun Listing.toEntity(): ListingEntity {
        return ListingEntity(
            id = this.id,
            sellerId = this.sellerId,
            category = this.category,
            title = this.title,
            description = this.description,
            price = this.price,
            image = this.image,
            deliveryMethod = this.delivery.method,
            deliveryLatitude = this.delivery.pickup?.latitude,
            deliveryLongitude = this.delivery.pickup?.longitude,
            createdAt = this.createdAt
        )
    }

    // chiedo al server solo la lista degli ID dei prodotti
    suspend fun getListingIds(
        beforeCreatedAt: String? = null,
        category: String? = null,
        text: String? = null,
        deliveryMethod: String? = null,
        maxDistanceKm: Double? = null,
        latitude: Double? = null,
        longitude: Double? = null
    ): ListingsPageResponse? {
        val sid = sessionLocalDataSource.getSessionId()
        if (sid.isNullOrBlank()) {
            Log.e("LISTINGREPOSITORY", "Nessun sessionId trovato: impossibile caricare gli ID")
            return null
        }

        return listingRemoteDataSource.getListings(
            sessionId = sid,
            beforeCreatedAt = beforeCreatedAt,
            category = category,
            text = text,
            deliveryMethod = deliveryMethod,
            maxDistanceKm = maxDistanceKm,
            latitude = latitude,
            longitude = longitude
        )
    }

    // recupero il dettaglio di un singolo prodotto
    suspend fun getListingDetail(listingId: Int): ListingEntity? {
        // controllo se il prodotto è già in cache su Room
        val cached = listingLocalDataSource.getListing(listingId)
        val isIncompletePickup = cached != null &&
                cached.deliveryMethod.equals("pickup", ignoreCase = true) &&
                (cached.deliveryLatitude == null || cached.deliveryLongitude == null)

        if (cached != null && !isIncompletePickup) {
            Log.d("LISTINGREPOSITORY", "CACHE HIT per prodotto id=$listingId (${cached.title})")
            return cached
        }

        // se manca in Room, lo scarico dal server
        Log.d("LISTINGREPOSITORY", "CACHE MISS per prodotto id=$listingId -> scarico dalla rete...")
        val sid = sessionLocalDataSource.getSessionId() ?: return null
        val remote = listingRemoteDataSource.getListingById(sid, listingId) ?: return null

        val entity = remote.toEntity()
        listingLocalDataSource.saveListing(entity)
        return entity
    }

    // scarico ID per vetrina sempre  dal server
    suspend fun getListingsPage(
        beforeCreatedAt: String? = null,
        category: String? = null,
        text: String? = null,
        deliveryMethod: String? = null,
        maxDistanceKm: Double? = null,
        latitude: Double? = null,
        longitude: Double? = null
    ): ListingsFeedResult {
        val sid = sessionLocalDataSource.getSessionId()
        if (sid.isNullOrBlank()) {
            Log.e("LISTINGREPOSITORY", "Nessun sessionId trovato: impossibile caricare la vetrina")
            return ListingsFeedResult(emptyList(), null)
        }

        // chiedo sempre al server la lista aggiornata degli ID
        val page = listingRemoteDataSource.getListings(
            sessionId = sid,
            beforeCreatedAt = beforeCreatedAt,
            category = category,
            text = text,
            deliveryMethod = deliveryMethod,
            maxDistanceKm = maxDistanceKm,
            latitude = latitude,
            longitude = longitude
        ) ?: return ListingsFeedResult(emptyList(), null)

        // recupero il dettaglio controllando se ce l'ho già in locale
        val resolvedItems = mutableListOf<ListingEntity>()
        for (id in page.results) {
            val detail = getListingDetail(id)
            if (detail != null) {
                resolvedItems.add(detail)
            }
        }

        Log.d("LISTINGREPOSITORY", "Vetrina pronta: ${resolvedItems.size} prodotti, nextCursor=${page.nextBeforeCreatedAt}")
        return ListingsFeedResult(
            items = resolvedItems,
            nextBeforeCreatedAt = page.nextBeforeCreatedAt
        )
    }

    // scarido ID per "i miei prodotti" sempre dal server
    suspend fun getMyActiveListings(): List<ListingEntity> {
        val sid = sessionLocalDataSource.getSessionId() ?: return emptyList()

        val response = listingRemoteDataSource.getMyListings(sid) ?: return emptyList()

        val resolvedItems = mutableListOf<ListingEntity>()
        for (id in response.results) {
            val detail = getListingDetail(id)
            if (detail != null) {
                resolvedItems.add(detail)
            }
        }

        Log.d("LISTINGREPOSITORY", "I miei prodotti attivi caricati: ${resolvedItems.size}")
        return resolvedItems
    }

    // chiede al server solo gli ID dei miei prodotti attualmente in vendita
    suspend fun getMyActiveListingIds(): List<Int> {
        val sid = sessionLocalDataSource.getSessionId() ?: return emptyList()
        val response = listingRemoteDataSource.getMyListings(sid) ?: return emptyList()
        Log.d("LISTINGREPOSITORY", "ID miei prodotti attivi: ${response.results}")
        return response.results
    }

    // pubblico un prodotto, invio al server e salvo in Room
    suspend fun createListing(request: CreateListingRequest): ListingEntity? {
        val sid = sessionLocalDataSource.getSessionId() ?: return null

        Log.d("LISTINGREPOSITORY", "Pubblicazione nuovo prodotto: ${request.title}")
        val created = listingRemoteDataSource.createListing(sid, request) ?: return null

        val entity = created.toEntity()
        listingLocalDataSource.saveListing(entity)
        Log.d("LISTINGREPOSITORY", "Prodotto pubblicato e salvato in cache: id=${entity.id}")
        return entity
    }

    // elimino prodotto sul server e pulisco la cache di Room
    suspend fun withdrawListing(listingId: Int): Boolean {
        val sid = sessionLocalDataSource.getSessionId() ?: return false

        Log.d("LISTINGREPOSITORY", "Ritiro prodotto id=$listingId...")
        val success = listingRemoteDataSource.withdrawListing(sid, listingId)
        if (success) {
            listingLocalDataSource.deleteListing(listingId)
            Log.d("LISTINGREPOSITORY", "Prodotto id=$listingId ritirato e rimosso da Room")
        }
        return success
    }
}