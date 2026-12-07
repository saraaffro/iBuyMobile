package com.example.myapplication.view

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ModifyProfileScreen(onBackProfileClick: () -> Unit, onBackSellingClick : () -> Unit, onBackPurchaseClick : () -> Unit) {
    Column() {
        Text(text = "- se modificato profilo da schermata profilo")
        Button(onClick = onBackProfileClick) {
            Text("Torna al Profilo")
        }

        Text(text = "- se modificato profilo da schermata vendita")
        Button(onClick = onBackSellingClick) {
            Text("Torna alla vendita")
        }

        Text(text = "- se modificato profilo da schermata acquisto")
        Button(onClick = onBackPurchaseClick) {
            Text("Torna all'acquisto")
        }
    }

}