package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.PaymentCard
import com.example.myapplication.data.remote.ShippingAddress
import com.example.myapplication.data.remote.UpdateProfileRequest
import com.example.myapplication.data.remote.UserProfile
import com.example.myapplication.data.repository.ListingRepository
import com.example.myapplication.data.repository.LocationRepository
import com.example.myapplication.data.repository.PurchaseRepository
import com.example.myapplication.data.repository.UserRepository
import kotlinx.coroutines.launch

/*
 tutto ciò che l'utente scrive quando modifica, "brutta copia" di quello che poi appare nel profilo
 inizialmente tutto vuoto
 */
data class ProfileFormState(
    val firstName: String = "",
    val lastName: String = "",
    val phoneNumber: String = "",
    val cardNumber: String = "",
    val cardholderName: String = "",
    val expirationMonth: String = "",
    val expirationYear: String = "",
    val securityCode: String = "",
    val payoutIban: String = "",
    val street: String = "",
    val postalCode: String = "",
    val province: String = "",
    val city: String = "",
    val country: String = ""
)

class ProfileViewModel(
    val userRepository: UserRepository,
    val listingRepository: ListingRepository,
    val purchaseRepository: PurchaseRepository,
    val locationRepository: LocationRepository
) : ViewModel() {

    var isLoading by mutableStateOf(true)
        private set

    var isSaving by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    var profile by mutableStateOf<UserProfile?>(null)
        private set

    // brutta copia dei campi mentre l'utente li modifica
    var form by mutableStateOf(ProfileFormState())
        private set

    // vale "seller" o "buyer" se la finestra di visualizzazione è aperta
    var openedTermsType by mutableStateOf<String?>(null)
        private set

    var termsText by mutableStateOf<String?>(null)
        private set

    var isLoadingTerms by mutableStateOf(false)
        private set

    var isLoadingMyProducts by mutableStateOf(false)
        private set

    var myActiveIds by mutableStateOf<List<Int>>(emptyList())
        private set

    var mySoldIds by mutableStateOf<List<Int>>(emptyList())
        private set

    val formattedShippingAddress: String
        get() {
            val addr = profile?.shippingAddress ?: return ""
            return "${addr.street}, ${addr.postalCode} ${addr.city} (${addr.province}), ${addr.country}"
        }

    val canSell: Boolean
        get() {
            val user = profile
            return !user?.firstName.isNullOrBlank() &&
                    !user?.lastName.isNullOrBlank() &&
                    !user?.profilePicture.isNullOrBlank() &&
                    !user?.phoneNumber.isNullOrBlank() &&
                    !user?.payoutIban.isNullOrBlank() &&
                    user?.sellerTermsAccepted == true
        }

    val hasCompleteShippingAddress: Boolean
        get() {
            val addr = profile?.shippingAddress ?: return false
            return !addr.street.isNullOrBlank() &&
                    !addr.postalCode.isNullOrBlank() &&
                    !addr.city.isNullOrBlank() &&
                    !addr.province.isNullOrBlank() &&
                    !addr.country.isNullOrBlank()
        }

    val canBuy: Boolean
        get() {
            val user = profile
            return !user?.firstName.isNullOrBlank() &&
                    !user?.lastName.isNullOrBlank() &&
                    !user?.paymentCard?.number.isNullOrBlank() &&
                    user?.buyerTermsAccepted == true
        }

    // foto profilo temporanea
    private val placeholderProfilePicBase64 =
        "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNk+A8AAQUBAScY42YAAAAASUVORK5CYII="

    // validazione iban e carta
    private val ibanRegex = Regex("^[A-Z]{2}[0-9]{2}[A-Z][0-9]{5}$")
    private val cardNumberRegex = Regex("^[0-9]{4}$")
    private val cvvRegex = Regex("^[0-9]{3}$")
    fun loadProfile() {
        viewModelScope.launch {
            isLoading = true
            error = null

            val result = userRepository.getMyProfile()

            if (result != null) {
                profile = result
                prepareForm()
            } else {
                error = "Impossibile caricare il profilo. Riprova."
            }

            isLoading = false
        }
    }

    fun canBuyListing(deliveryMethod: String): Boolean {
        if (!canBuy) return false
        return if (deliveryMethod == "pickup") true else hasCompleteShippingAddress
    }

    // copia i dati reali di profile dentro form per aggiornare il profilo
    fun prepareForm() {
        val user = profile
        form = ProfileFormState(
            firstName = user?.firstName.orEmpty(),
            lastName = user?.lastName.orEmpty(),
            phoneNumber = user?.phoneNumber.orEmpty(),
            cardNumber = user?.paymentCard?.number.orEmpty(),
            cardholderName = user?.paymentCard?.cardholderName.orEmpty(),
            expirationMonth = user?.paymentCard?.expirationMonth?.toString().orEmpty(),
            expirationYear = user?.paymentCard?.expirationYear?.toString().orEmpty(),
            securityCode = user?.paymentCard?.securityCode.orEmpty(),
            payoutIban = user?.payoutIban.orEmpty(),
            street = user?.shippingAddress?.street.orEmpty(),
            postalCode = user?.shippingAddress?.postalCode.orEmpty(),
            province = user?.shippingAddress?.province.orEmpty(),
            city = user?.shippingAddress?.city.orEmpty(),
            country = user?.shippingAddress?.country.orEmpty()
        )
        error = null
    }

    // viene chiamata da ModifyProfileScreen ogni volta che l'utente digita una lettera
    fun updateForm(updatedForm: ProfileFormState) {
        form = updatedForm
    }

    fun saveProfile(onSuccess: () -> Unit) {
        viewModelScope.launch {
            error = null

            val hasAnyAddressField = form.street.isNotBlank() ||
                    form.postalCode.isNotBlank() ||
                    form.city.isNotBlank() ||
                    form.province.isNotBlank() ||
                    form.country.isNotBlank()

            val shippingAddress = if (hasAnyAddressField) {
                if (form.street.isBlank() || form.postalCode.isBlank() ||
                    form.city.isBlank() || form.province.isBlank() || form.country.isBlank()
                ) {
                    error = "Per salvare l'indirizzo compila tutti i campi (via, CAP, provincia, città, stato)."
                    return@launch // mi fermo qui e non chiamo il server
                }
                ShippingAddress(
                    street = form.street.trim(),
                    postalCode = form.postalCode.trim(),
                    city = form.city.trim(),
                    province = form.province.trim(),
                    country = form.country.trim()
                )
            } else {
                // se non ha scritto nulla
                null
            }

            val cleanFirstName = form.firstName.trim()
            val cleanLastName = form.lastName.trim()

            if (cleanFirstName.length > 15) {
                error = "Il nome può contenere al massimo 15 caratteri."
                return@launch
            }
            if (cleanLastName.length > 15) {
                error = "Il cognome può contenere al massimo 15 caratteri."
                return@launch
            }

            val cleanIban = form.payoutIban.trim().uppercase()
            val validIban = if (cleanIban.isNotBlank()) {
                if (!ibanRegex.matches(cleanIban)) {
                    error = "IBAN non valido: usa 10 caratteri (2 lettere, 2 cifre, 1 lettera, 5 cifre, es. IT00A12345)."
                    return@launch
                }
                cleanIban
            } else {

                null
            }

            val hasAnyCardField = form.cardNumber.isNotBlank() ||
                    form.cardholderName.isNotBlank() ||
                    form.expirationMonth.isNotBlank() ||
                    form.expirationYear.isNotBlank() ||
                    form.securityCode.isNotBlank()


            val savedCard = profile?.paymentCard
            val cardChanged = form.cardNumber.trim() != savedCard?.number.orEmpty() ||
                    form.cardholderName.trim() != savedCard?.cardholderName.orEmpty() ||
                    form.expirationMonth.trim() != savedCard?.expirationMonth?.toString().orEmpty() ||
                    form.expirationYear.trim() != savedCard?.expirationYear?.toString().orEmpty() ||
                    form.securityCode.trim() != savedCard?.securityCode.orEmpty()

            val paymentCard = if (hasAnyCardField && cardChanged) {
                val cleanNumber = form.cardNumber.trim()
                val cleanHolder = form.cardholderName.trim()
                val cleanMonth = form.expirationMonth.trim()
                val cleanYear = form.expirationYear.trim()
                val cleanCvv = form.securityCode.trim()

                if (!cardNumberRegex.matches(cleanNumber)) {
                    error = "Il numero della carta deve essere di esattamente 4 cifre."
                    return@launch
                }

                if (cleanHolder.isBlank()) {
                    error = "Inserisci il nome dell'intestatario della carta."
                    return@launch
                }

                val month = cleanMonth.toIntOrNull()
                if (month == null || month !in 1..12) {
                    error = "Inserisci un mese di scadenza valido (da 1 a 12)."
                    return@launch
                }

                val year = cleanYear.toIntOrNull()
                if (year == null || cleanYear.length != 4) {
                    error = "Inserisci un anno di scadenza a 4 cifre (es. 2028)."
                    return@launch
                }

                if (!cvvRegex.matches(cleanCvv)) {
                    error = "Il codice segreto (CVV) deve essere di esattamente 3 cifre."
                    return@launch
                }

                PaymentCard(
                    number = cleanNumber,
                    cardholderName = cleanHolder,
                    expirationMonth = month,
                    expirationYear = year,
                    securityCode = cleanCvv
                )
            } else {

                null
            }

            /*
            `.takeIf { it.isNotBlank() }` trasforma una stringa vuota in null,
            così i campi lasciati vuoti non sovrascrivono nulla sul server
             */
        val request = UpdateProfileRequest(
            firstName = cleanFirstName.takeIf { it.isNotBlank() },
            lastName = cleanLastName.takeIf { it.isNotBlank() },
            profilePicture = profile?.profilePicture ?: placeholderProfilePicBase64,
            phoneNumber = form.phoneNumber.trim().takeIf { it.isNotBlank() },
            payoutIban = validIban,
            paymentCard = paymentCard,
            shippingAddress = shippingAddress
        )

            // INVIO AL SERVER
            isSaving = true
            val updatedProfile = userRepository.updateMyProfile(request)
            isSaving = false

            if (updatedProfile != null) {
                profile = updatedProfile
                // torno su ProfileScreen
                onSuccess()
            } else {
                error = "Errore durante il salvataggio. Controlla i dati e riprova."
            }
        }
    }


    // apre la finestra e scarica il testo delle condizioni
    fun openTerms(type: String) {
        openedTermsType = type
        termsText = null
        isLoadingTerms = true

        viewModelScope.launch {
            val text = if (type == "seller") {
                userRepository.getSellerTerms(lang = "IT")
            } else {
                userRepository.getBuyerTerms(lang = "IT")
            }

            termsText = text ?: "Impossibile caricare il testo delle condizioni."
            isLoadingTerms = false
        }
    }

    // chiude la finestra delle condizioni
    fun closeTerms() {
        openedTermsType = null
        termsText = null
    }

    fun acceptOpenedTerms() {
        val type = openedTermsType ?: return

        viewModelScope.launch {
            isSaving = true
            error = null

            val request = if (type == "seller") {
                UpdateProfileRequest(sellerTermsAccepted = true)
            } else {
                UpdateProfileRequest(buyerTermsAccepted = true)
            }

            val updatedProfile = userRepository.updateMyProfile(request)
            isSaving = false

            if (updatedProfile != null) {
                profile = updatedProfile
                closeTerms()
            } else {
                error = "Errore nell'accettazione delle condizioni. Riprova."
            }
        }
    }

    fun loadMyProducts() {
        viewModelScope.launch {
            isLoadingMyProducts = true

            myActiveIds = listingRepository.getMyActiveListingIds()
            mySoldIds = purchaseRepository.getMySoldListingIds()

            isLoadingMyProducts = false
        }
    }

    // crea il ViewModel del singolo prodotto da usare in ProductCardItem
    fun createItemViewModel(listingId: Int): ItemViewModel {
        return ItemViewModel(
            listingId = listingId,
            listingRepository = listingRepository,
            purchaseRepository = purchaseRepository,
            locationRepository = locationRepository
        )
    }
}