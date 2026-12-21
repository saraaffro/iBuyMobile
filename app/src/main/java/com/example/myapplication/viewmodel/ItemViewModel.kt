package com.example.myapplication.viewmodel

/*
gestisce la visualizzazione dei dettagli di un prodotto
 */


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.data.repository.ListingRepository
import kotlinx.coroutines.launch

class ItemViewModel(
    private val listingId: Int,
    private val listingRepository: ListingRepository
) : ViewModel() {

    var isLoading by mutableStateOf(true)
        private set

    var product by mutableStateOf<ListingEntity?>(null)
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
}