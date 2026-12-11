package com.example.myapplication.test

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.remote.CategoryRemoteDataSource
import com.example.myapplication.data.remote.ListingRemoteDataSource
import com.example.myapplication.data.remote.PurchaseRemoteDataSource
import com.example.myapplication.data.remote.TermsRemoteDataSource
import com.example.myapplication.data.remote.UpdateProfileRequest
import com.example.myapplication.data.remote.UserRemoteDataSource
import kotlinx.coroutines.launch

@Composable
fun TestNetworkScreen() {
    val scope = rememberCoroutineScope()
    val userRemote = remember { UserRemoteDataSource() }
    val categoryRemote = remember { CategoryRemoteDataSource() }
    val listingRemote = remember { ListingRemoteDataSource() }
    val purchaseRemote = remember { PurchaseRemoteDataSource() }
    val termsRemote = remember { TermsRemoteDataSource() }

    var currentSid by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Button(onClick = {
            scope.launch {
                val res = userRemote.registerUser()
                if (res != null) currentSid = res.sessionId
            }
        }) {
            Text(text = "Registra utente (POST /users)")
        }

        Button(onClick = {
            scope.launch {
                userRemote.getMyProfile(currentSid)
            }
        }) {
            Text(text = "Il mio profilo (GET /users/me)")
        }

        Button(onClick = {
            scope.launch {
                val update = UpdateProfileRequest(
                    firstName = "Giulia",
                    lastName = "Bianchi",
                    phoneNumber = "+393331234567"
                )
                userRemote.updateMyProfile(currentSid, update)
            }
        }) {
            Text(text = "Aggiorna profilo (PATCH /users/me)")
        }

        Button(onClick = {
            scope.launch {
                userRemote.getPublicUser(currentSid, userId = 2)
            }
        }) {
            Text(text = "Leggi utente 2 (GET /users/2)")
        }

        Button(onClick = {
            scope.launch {
                categoryRemote.getCategories(sessionId = currentSid, lang = "IT")
            }
        }) {
            Text("Leggi categorie (GET /categories)")
        }

        Button(onClick = {
            scope.launch {
                val page = listingRemote.getListings(sessionId = currentSid)
                // se ci sono prodotti scarico subito il dettaglio del primo ID
                val firstId = page?.results?.firstOrNull()
                if (firstId != null) {
                    listingRemote.getListingById(sessionId = currentSid, listingId = firstId)
                }
            }
        }) {
            Text(text = "Leggi vetrina (GET /listings)")
        }

        Button(onClick = {
            scope.launch {
                purchaseRemote.getMySales(sessionId = currentSid)
            }
        }) {
            Text("Leggi le mie vendite (GET /purchases/sales)")
        }

        Button(onClick = {
            scope.launch {
                termsRemote.getBuyerTerms(sessionId = currentSid, lang = "IT")
                termsRemote.getSellerTerms(sessionId = currentSid, lang = "IT")
            }
        }) {
            Text("Leggi condizioni (GET /terms)")
        }
    }
}