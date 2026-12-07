package com.example.myapplication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ProductDetailScreen(onBackHomeClick: () -> Unit, onPurchaseClick: () -> Unit, onBackMyProductsClick : () -> Unit){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Text(text = "DETTAGLI PRODOTTO")
            Text(text = "- se proveniente da home")
            Button(onClick = onBackHomeClick) {
                Text(text = "Torna alla vetrina")
            }
            Button(onClick = onPurchaseClick) {
                Text(text = "ACQUISTA")
            }

            Text(text = "- se proveniente da profilo utente")
            Button(onClick = onBackMyProductsClick) {
                Text(text = "Torna ai tuoi prodotti")
            }
            Text(text = "-- se prodotto IN VENDITA")
            Button(onClick = onBackMyProductsClick) {
                Text(text = "Rimuovi prodotto")
            }

        }
    }
}