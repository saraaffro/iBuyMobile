package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun ProductDetailScreen(
    onBackClick: () -> Unit,
    onPurchaseClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "< Torna alla vetrina",
            color = IBuyColors.SageDark,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .clickable(onClick = onBackClick)
                .padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Immagine prodotto
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(IBuyColors.SageLight),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Image,
                contentDescription = null,
                tint = IBuyColors.SageDark,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Lampada in ceramica", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = IBuyColors.TextPrimary)
        Spacer(modifier = Modifier.height(4.dp))
        Text("68,00 €", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = IBuyColors.SageDark)

        Spacer(modifier = Modifier.height(12.dp))

        // Venditore
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(IBuyColors.SageLight),
                contentAlignment = Alignment.Center
            ) {
                Text("MR", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = IBuyColors.SageDark)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text("Venduto da Marta Rossi", fontSize = 14.sp, color = IBuyColors.TextSecondary)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Card Descrizione
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Descrizione", fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "Lampada artigianale color salvia, in ottime condizioni.",
                    color = IBuyColors.TextSecondary,
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Card Consegna + Mappa luogo consegna
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Consegna", fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Consegna a mano · 2 km da te", color = IBuyColors.TextSecondary, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(IBuyColors.SageLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Posizione del ritiro (Mappa)", color = IBuyColors.SageDark, fontSize = 13.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onPurchaseClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            Text("Acquista", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}