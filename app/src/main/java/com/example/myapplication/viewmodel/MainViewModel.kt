package com.example.myapplication.viewmodel


import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.data.remote.Category
import com.example.myapplication.data.repository.CategoryRepository
import com.example.myapplication.data.repository.UserRepository
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

data class SessionState(
    val isLoading: Boolean = true,
    val isSessionReady: Boolean = false,
    val error: String? = null
)

class MainViewModel(val userRepository: UserRepository, val categoryRepository: CategoryRepository) : ViewModel(){
    val history = mutableListOf("HOME")
    var currentPage by mutableStateOf("HOME")
        private set

    var sessionState by mutableStateOf(SessionState())
        private set

    var categories by mutableStateOf<List<Category>>(emptyList())
        private set

    var selectedProduct by mutableStateOf<ListingEntity?>(null)
        private set

    fun goTo(page: String) {
        history.add(page)
        currentPage = page
    }

    fun goBack() {
        if (history.size > 1) {
            history.removeAt(history.lastIndex)
            currentPage = history.last()
        }
    }

    fun selectTab(tab: String) {
        history.clear()
        history.add(tab)
        currentPage = tab
    }

    fun openProductDetail(product: ListingEntity) {
        selectedProduct = product
        goTo("PRODUCT_DETAIL")
    }

    fun initSession(){
        viewModelScope.launch {
            sessionState = sessionState.copy(isLoading = true, isSessionReady = false, error = null)

            try{
                val sid = userRepository.verifySession()

                if(sid != null) {
                    categories = categoryRepository.getCategories(lang = "IT")
                    Log.d("SESSIONE", "Categorie caricate: ${categories.size}")
                    sessionState =
                        sessionState.copy(isLoading = false, isSessionReady = true, error = null)
                } else{
                    sessionState = sessionState.copy(isLoading = false, isSessionReady = false, error = "Errore di caricamento sessione")
                }
            } catch (e: Exception){
                Log.d("SESSIONE", "Errore di caricamento sessione: ${e.message}")
                sessionState = sessionState.copy(
                    isLoading = false,
                    isSessionReady = false,
                    error = "Errore imprevisto: ${e.message}"
                )
            }
        }
    }

    init {
        initSession()
    }
}
