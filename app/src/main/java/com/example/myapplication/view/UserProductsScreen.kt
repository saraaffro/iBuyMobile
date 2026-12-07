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
fun UserProductsScreen(onBackProfileClick : () -> Unit, onProductClick : () -> Unit){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Button(onClick = onBackProfileClick) {
                Text("Torna al Profilo")
            }

            Text(text = "I TUOI PRODOTTI")
            Text(text = "prodotto")
            Button(onProductClick){
                Text(text = "Dettagli prodotto")
            }
        }
    }
}