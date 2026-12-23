package com.example.myapplication

/*
gestisce il controllo dei requisiti del venditore
e il modulo di caricamento dell'annuncio
 */

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.CreateListingRequest
import com.example.myapplication.data.remote.Delivery
import com.example.myapplication.data.repository.ListingRepository
import kotlinx.coroutines.launch

data class SellFormState(
    val title: String = "",
    val categoryId: String = "",
    val price: String = "",
    val description: String = "",
    val deliveryMethod: String = "mail",
    val imageBase64: String = ""
)

class SellViewModel(
    private val listingRepository: ListingRepository
) : ViewModel() {

    var isPublishing by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    var form by mutableStateOf(SellFormState())
        private set

    private val placeholderImageBase64 =
        "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNk+A8AAQUBAScY42YAAAAASUVORK5CYII="

    // coordinate temporanee per il ritiro a mano finché non collego il GPS vero
    private val defaultLatitude = 45.4642
    private val defaultLongitude = 9.1900

    fun updateForm(updatedForm: SellFormState) {
        form = updatedForm
        error = null
    }

    fun resetForm() {
        form = SellFormState()
        error = null
    }

    fun publishListing(onSuccess: () -> Unit) {
        viewModelScope.launch {
            error = null

            val cleanTitle = form.title.trim()
            if (cleanTitle.isBlank()) {
                error = "Inserisci un titolo per il prodotto."
                return@launch
            }

            if (form.categoryId.isBlank()) {
                error = "Seleziona una categoria."
                return@launch
            }

           // accetto anche , per prezzo
            val parsedPrice = form.price.trim().replace(",", ".").toDoubleOrNull()
            if (parsedPrice == null || parsedPrice <= 0.0) {
                error = "Inserisci un prezzo maggiore di 0."
                return@launch
            }

            // se "pickup" mando anche coordinate; se spedizione restano null
            val delivery = if (form.deliveryMethod == "pickup") {
                Delivery(
                    method = "pickup",
                    latitude = defaultLatitude,
                    longitude = defaultLongitude
                )
            } else {
                Delivery(
                    method = "mail",
                    latitude = null,
                    longitude = null
                )
            }

            val request = CreateListingRequest(
                category = form.categoryId,
                title = cleanTitle,
                description = form.description.trim().takeIf { it.isNotBlank() },
                price = parsedPrice,
                image = form.imageBase64.ifBlank { placeholderImageBase64 },
                delivery = delivery
            )

            isPublishing = true
            val createdListing = listingRepository.createListing(request)
            isPublishing = false

            if (createdListing != null) {
                resetForm()
                onSuccess()
            } else {
                error = "Errore durante la pubblicazione. Riprova."
            }
        }
    }
}