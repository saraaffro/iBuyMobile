package com.example.myapplication.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun PurchaseScreen(onBackHomeClick: () -> Unit, onEditClick: () -> Unit){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Text(text = "- se per posta, indirizzo e condizioni ok: ACQUISTO COMPLETATO")

            Text(text = "- se a mano e indirizzo ok: ACQUISTO COMPLETATO")
            Text(text = "-- contatta il venditore per la consegna a mano: numero telefono + posizione")

            Button(onClick = onBackHomeClick) {
                Text(text = "Torna alla Vetrina")
            }

            Text(text = "- se per posta e manca indirizzo o condizioni: MODIFICA PROFILO")
            Button(onClick = onEditClick) {
                Text(text = "Modifica profilo")
            }

        }
    }
}