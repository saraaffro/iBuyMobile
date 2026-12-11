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
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.data.local.ListingLocalDataSource
import kotlinx.coroutines.launch

@Composable
fun TestRoomScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val listingLocalDataSource = remember {
        val db = AppDatabase.create(context)
        ListingLocalDataSource(db.listingDao())
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Button(onClick = {
            scope.launch {
                Log.d("TestRoom", "Click su Salva prodotto")
                val mockListing = ListingEntity(
                    id = 101,
                    sellerId = 2,
                    category = "HOME",
                    title = "Lampada in ceramica",
                    description = "Lampada vintage in ottime condizioni",
                    price = 68.00,
                    image = "base64_immagine_di_prova",
                    deliveryMethod = "pickup",
                    deliveryLatitude = 45.4642,
                    deliveryLongitude = 9.1900,
                    createdAt = "2026-12-11T10:00:00.000Z"
                )
                listingLocalDataSource.saveListing(mockListing)
            }
        }) {
            Text("Salva prodotto nel DB")
        }

        Button(onClick = {
            scope.launch {
                Log.d("TestRoom", "Click su Leggi prodotto")
                val result = listingLocalDataSource.getListing(101)
                Log.d("TestRoom", "Risultato letto in TestRoomScreen: $result")
            }
        }) {
            Text("Leggi prodotto dal DB")
        }

        Button(onClick = {
            scope.launch {
                Log.d("TestRoom", "Click su Elimina prodotto")
                listingLocalDataSource.deleteListing(101)
            }
        }) {
            Text("Elimina prodotto dal DB")
        }
    }
}