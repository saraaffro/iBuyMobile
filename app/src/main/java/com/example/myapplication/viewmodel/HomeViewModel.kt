package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.ListingRepository
import com.example.myapplication.data.repository.LocationRepository
import com.example.myapplication.data.repository.PurchaseRepository
import kotlinx.coroutines.launch

class HomeViewModel(
    val listingRepository: ListingRepository,
    val purchaseRepository: PurchaseRepository,
    val locationRepository: LocationRepository
) : ViewModel() {

    var isLoading by mutableStateOf(true)
        private set
    var productIds by mutableStateOf<List<Int>>(emptyList())
        private set

    fun loadProducts() {
        viewModelScope.launch {
            isLoading = true

            val page = listingRepository.getListingIds()

            productIds = page?.results ?: emptyList()

            isLoading = false
        }
    }

    fun createItemViewModel(listingId: Int): ItemViewModel {
        return ItemViewModel(
            listingId = listingId,
            listingRepository = listingRepository,
            purchaseRepository = purchaseRepository,
            locationRepository = locationRepository
        )
    }
}