package com.example.myapplication.viewmodel

/*
gestisce la visualizzazione dei dettagli di un prodotto
e le azioni sul singolo annuncio (acquisto e ritiro)
 */

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.data.remote.Purchase
import com.example.myapplication.data.repository.ListingRepository
import com.example.myapplication.data.repository.LocationRepository
import com.example.myapplication.data.repository.PurchaseRepository
import kotlinx.coroutines.launch

class ItemViewModel(
    private val listingId: Int,
    private val listingRepository: ListingRepository,
    private val purchaseRepository: PurchaseRepository,
    private val locationRepository: LocationRepository
) : ViewModel() {

    var isLoading by mutableStateOf(true)
        private set

    var product by mutableStateOf<ListingEntity?>(null)
        private set

    var isActionLoading by mutableStateOf(false)
        private set

    var actionError by mutableStateOf<String?>(null)
        private set

    var purchaseReceipt by mutableStateOf<Purchase?>(null)
        private set

    // Indirizzo testuale per la schermata di conferma acquisto (ritiro a mano)
    var pickupAddress by mutableStateOf<String?>(null)
        private set

    var isAddressLoading by mutableStateOf(false)
        private set

    init {
        loadDetail()
    }

    fun loadDetail() {
        viewModelScope.launch {
            isLoading = true
            product = listingRepository.getListingDetail(listingId)
            isLoading = false
        }
    }

    fun loadPickupAddress(latitude: Double, longitude: Double) {
        if (pickupAddress != null || isAddressLoading) return

        viewModelScope.launch {
            isAddressLoading = true
            pickupAddress = locationRepository.getAddressFromCoordinates(latitude, longitude)
            isAddressLoading = false
        }
    }

    fun clearError() {
        actionError = null
    }

    fun buyProduct(onSuccess: () -> Unit) {
        viewModelScope.launch {
            actionError = null
            isActionLoading = true

            val receipt = purchaseRepository.buyListing(listingId)
            isActionLoading = false

            if (receipt != null) {
                purchaseReceipt = receipt
                onSuccess()
            } else {
                actionError = "Pagamento rifiutato o prodotto non più disponibile. Verifica la carta di credito e riprova."
            }
        }
    }

    fun withdrawProduct(onSuccess: () -> Unit) {
        viewModelScope.launch {
            actionError = null
            isActionLoading = true

            val withdrawn = listingRepository.withdrawListing(listingId)
            isActionLoading = false

            if (withdrawn) {
                onSuccess()
            } else {
                actionError = "Impossibile ritirare l'annuncio. Riprova."
            }
        }
    }
}