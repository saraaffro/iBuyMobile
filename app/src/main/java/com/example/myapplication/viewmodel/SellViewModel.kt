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
import com.example.myapplication.data.remote.PickupCoordinates
import com.example.myapplication.data.repository.ListingRepository
import com.example.myapplication.data.repository.LocationRepository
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
    private val listingRepository: ListingRepository,
    private val locationRepository: LocationRepository
) : ViewModel() {

    var isPublishing by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    var form by mutableStateOf(SellFormState())
        private set

    private val placeholderImageBase64 =
        "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNk+A8AAQUBAScY42YAAAAASUVORK5CYII="

    var deliveryLatitude by mutableStateOf<Double?>(null)
        private set

    var deliveryLongitude by mutableStateOf<Double?>(null)
        private set

    var isLocationLoading by mutableStateOf(false)
        private set

    var locationError by mutableStateOf<String?>(null)
        private set

    // quando diventa true apre il popup di sistema per il permesso GPS
    var needsLocationPermission by mutableStateOf(false)
        private set

    fun updateForm(updatedForm: SellFormState) {
        val switchedToPickup =
            form.deliveryMethod != "pickup" && updatedForm.deliveryMethod == "pickup"

        form = updatedForm
        error = null

        // appena l'utente passa a "Ritiro a mano", inizio a rilevare la posizione
        if (switchedToPickup && deliveryLatitude == null) {
            requestLocation()
        }
    }

    fun resetForm() {
        form = SellFormState()
        error = null
        deliveryLatitude = null
        deliveryLongitude = null
        locationError = null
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

            // accetto anche la virgola per il prezzo
            val parsedPrice = form.price.trim().replace(",", ".").toDoubleOrNull()
            if (parsedPrice == null || parsedPrice <= 0.0) {
                error = "Inserisci un prezzo maggiore di 0."
                return@launch
            }

            // se "pickup" mando anche coordinate; se spedizione restano null
            val delivery = if (form.deliveryMethod == "pickup") {
                val lat = deliveryLatitude
                val lon = deliveryLongitude
                if (lat != null && lon != null) {
                    Delivery(
                        method = "pickup",
                        pickup = PickupCoordinates(
                            latitude = lat,
                            longitude = lon
                        )
                    )
                } else {
                    error = "Attendi il rilevamento della posizione per il ritiro a mano."
                    return@launch
                }
            } else {
                Delivery(method = "mail")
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

    // chiamato quando l'utente sceglie "Ritiro a mano" o preme "Rileva/Aggiorna posizione"
    fun requestLocation() {
        if (locationRepository.hasLocationPermission()) {
            fetchCurrentLocation()
        } else {
            needsLocationPermission = true
        }
    }

    // chiamato da MyApp appena l'utente risponde al popup di sistema
    fun onLocationPermissionResult(isGranted: Boolean) {
        needsLocationPermission = false
        if (isGranted) {
            fetchCurrentLocation()
        } else {
            locationError = "Permesso di localizzazione negato: necessario per il ritiro a mano."
        }
    }

    private fun fetchCurrentLocation() {
        if (isLocationLoading) return
        viewModelScope.launch {
            isLocationLoading = true
            locationError = null

            val location = locationRepository.getCurrentLocation()
            isLocationLoading = false

            if (location != null) {
                deliveryLatitude = location.latitude
                deliveryLongitude = location.longitude
            } else {
                locationError = "Impossibile ottenere la posizione corrente. Controlla che il GPS sia attivo."
            }
        }
    }
}