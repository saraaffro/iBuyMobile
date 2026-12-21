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
    private val userRepository: UserRepository,
    private val listingRepository: ListingRepository,
    private val purchaseRepository: PurchaseRepository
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

    // vinee chiamata da ModifyProfileScreen ogni volta che l'utente digita una lettera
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

            val hasAnyCardField = form.cardNumber.isNotBlank() ||
                    form.cardholderName.isNotBlank() ||
                    form.expirationMonth.isNotBlank() ||
                    form.expirationYear.isNotBlank() ||
                    form.securityCode.isNotBlank()

            val paymentCard = if (hasAnyCardField) {
                val month = form.expirationMonth.trim().toIntOrNull()
                val year = form.expirationYear.trim().toIntOrNull()

                if (form.cardNumber.isBlank() || form.cardholderName.isBlank() ||
                    month == null || month !in 1..12 || year == null
                ) {
                    error = "Per salvare la carta inserisci numero, intestatario, mese e anno."
                    return@launch
                }

                PaymentCard(
                    number = form.cardNumber.trim(),
                    cardholderName = form.cardholderName.trim(),
                    expirationMonth = month,
                    expirationYear = year,
                    securityCode = form.securityCode.trim().takeIf { it.isNotBlank() }
                )
            } else {
                null
            }

            /*
            `.takeIf { it.isNotBlank() }` trasforma una stringa vuota in null,
            così i campi lasciati vuoti non sovrascrivono nulla sul server
             */
            val request = UpdateProfileRequest(
                firstName = form.firstName.trim().takeIf { it.isNotBlank() },
                lastName = form.lastName.trim().takeIf { it.isNotBlank() },
                phoneNumber = form.phoneNumber.trim().takeIf { it.isNotBlank() },
                payoutIban = form.payoutIban.trim().takeIf { it.isNotBlank() },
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

            // Chiediamo ai due repository solo le liste di ID
            myActiveIds = listingRepository.getMyActiveListingIds()
            mySoldIds = purchaseRepository.getMySoldListingIds()

            isLoadingMyProducts = false
        }
    }

    // crea il ViewModel del singolo prodotto da usare in ProductCardItem
    fun createItemViewModel(listingId: Int): ItemViewModel {
        return ItemViewModel(
            listingId = listingId,
            listingRepository = listingRepository
        )
    }
}