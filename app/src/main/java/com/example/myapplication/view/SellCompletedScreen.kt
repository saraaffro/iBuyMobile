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
fun SellCompletedScreen(onBackSellingClick: () -> Unit, onEditClick : () -> Unit){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Text(text = "- se tutto ok: VENDITA COMPLETATA")
            Button(onClick = onBackSellingClick) {
                Text(text = "Vendi altri prodotti")
            }

            Text(text = "- se manca iban o condizioni: MODIFICA PROFILO")
            Button(onClick = onEditClick) {
                Text(text = "Modifica profilo")
            }

        }
    }
}