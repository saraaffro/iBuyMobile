package com.example.myapplication.test


import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.local.ListingLocalDataSource
import com.example.myapplication.data.local.SessionLocalDataSource
import com.example.myapplication.data.local.sessionDataStore
import com.example.myapplication.data.remote.CategoryRemoteDataSource
import com.example.myapplication.data.remote.ListingRemoteDataSource
import com.example.myapplication.data.remote.PurchaseRemoteDataSource
import com.example.myapplication.data.remote.TermsRemoteDataSource
import com.example.myapplication.data.remote.UpdateProfileRequest
import com.example.myapplication.data.remote.UserRemoteDataSource
import com.example.myapplication.data.repository.CategoryRepository
import com.example.myapplication.data.repository.ListingRepository
import com.example.myapplication.data.repository.PurchaseRepository
import com.example.myapplication.data.repository.UserRepository
import kotlinx.coroutines.launch

@Composable
fun TestUserRepositoryScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val userRepository = remember {
        UserRepository(
            sessionLocalDataSource = SessionLocalDataSource(context.applicationContext.sessionDataStore),
            userRemoteDataSource = UserRemoteDataSource(),
            termsRemoteDataSource = TermsRemoteDataSource()
        )
    }
    val categoryRepository = remember {
        CategoryRepository(
            sessionLocalDataSource = SessionLocalDataSource(context.applicationContext.sessionDataStore),
            categoryRemoteDataSource = CategoryRemoteDataSource()
        )
    }

    val listingRepository = remember {
        val db = AppDatabase.create(context)
        ListingRepository(
            sessionLocalDataSource = SessionLocalDataSource(context.applicationContext.sessionDataStore),
            listingRemoteDataSource = ListingRemoteDataSource(),
            listingLocalDataSource = ListingLocalDataSource(db.listingDao())
        )
    }

    val purchaseRepository = remember {
        PurchaseRepository(
            sessionLocalDataSource = SessionLocalDataSource(context.applicationContext.sessionDataStore),
            purchaseRemoteDataSource = PurchaseRemoteDataSource()
        )
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Button(onClick = {
            scope.launch {
                val sid = userRepository.verifySession()
                val uid = userRepository.getMyUserId()
                Log.d("TestUserRepo", "Sessione attiva -> userId=$uid, sid=$sid")
            }
        }) {
            Text("Verifica / Crea Sessione")
        }

        Button(onClick = {
            scope.launch {
                val profile = userRepository.getMyProfile()
                Log.d("TestUserRepo", "Mio profilo -> $profile")
            }
        }) {
            Text("Leggi il mio profilo")
        }

        Button(onClick = {
            scope.launch {
                val updated = userRepository.updateMyProfile(
                    UpdateProfileRequest(
                        firstName = "Sara",
                        lastName = "Rossi",
                        phoneNumber = "+393331234567"
                    )
                )
                Log.d("TestUserRepo", "Profilo aggiornato -> $updated")
            }
        }) {
            Text("Aggiorna profilo")
        }

        Button(onClick = {
            scope.launch {
                val terms = userRepository.getBuyerTerms("IT")
                Log.d("TestUserRepo", "Condizioni acquirente -> $terms")
            }
        }) {
            Text("Leggi condizioni acquirente")
        }

        Button(onClick = {
            scope.launch {
                val categories = categoryRepository.getCategories(lang = "IT")
                Log.d("TestCategoryRepo", "Categorie ricevute (${categories.size}): $categories")
            }
        }) {
            Text("Leggi categorie")
        }

        Button(onClick = {
            scope.launch {
                val feed = listingRepository.getListingsPage()
                Log.d("TestListingRepo", "Ricevuti ${feed.items.size} prodotti, next=${feed.nextBeforeCreatedAt}")
            }
        }) {
            Text("Carica vetrina")
        }

        Button(onClick = {
            scope.launch {
                val soldIds = purchaseRepository.getMySoldListingIds()
                Log.d("TestPurchaseRepo", "ID prodotti venduti: $soldIds")
            }
        }) {
            Text("Leggi le mie vendite")
        }
    }
}