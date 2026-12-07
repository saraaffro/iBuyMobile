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
fun ProfileScreen(onEditClick: () -> Unit, onMyProductsClick : () -> Unit){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Text(text = "Profilo")
            Button(onEditClick){
                Text(text = "Modifica profilo")
            }

            Text(text = "I miei prodotti")
            Button(onMyProductsClick){
                Text(text = "Vedi Prodotti")
            }

        }

    }
}