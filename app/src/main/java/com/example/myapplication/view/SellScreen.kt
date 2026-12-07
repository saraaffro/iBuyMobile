package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun SellScreen(onSellingClick: () -> Unit) {
    var deliveryMethod by remember { mutableStateOf("A MANO") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Inserzione", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = IBuyColors.TextPrimary)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            "Compila i campi obbligatori per mettere in vendita un prodotto.",
            fontSize = 13.sp,
            color = IBuyColors.TextSecondary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Box Aggiungi immagine
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.SageLight,
            border = BorderStroke(1.dp, IBuyColors.SageDark)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Image, contentDescription = null, tint = IBuyColors.SageDark, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Aggiungi immagine", fontWeight = FontWeight.SemiBold, color = IBuyColors.SageDark)
                    Text("Formati e dimensioni gestiti dall'app", fontSize = 12.sp, color = IBuyColors.TextSecondary)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Titolo
        FormLabel("Titolo", "max 30 caratteri")
        MockInputBox("Titolo dell'inserzione")

        Spacer(modifier = Modifier.height(14.dp))

        // Categoria
        FormLabel("Categoria")
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Seleziona categoria", color = IBuyColors.TextPrimary, fontWeight = FontWeight.Medium)
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = IBuyColors.TextSecondary)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Prezzo
        FormLabel("Prezzo")
        MockInputBox("0,00 €")

        Spacer(modifier = Modifier.height(14.dp))

        // Descrizione
        FormLabel("Descrizione", "opzionale, max 1000 caratteri")
        MockInputBox("Descrivi il prodotto", minHeight = 100.dp)

        Spacer(modifier = Modifier.height(16.dp))

        // Modalità di consegna
        FormLabel("Modalità di consegna")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DeliveryChip(
                text = "A mano",
                selected = deliveryMethod == "A MANO",
                onClick = { deliveryMethod = "A MANO" },
                modifier = Modifier.weight(1f)
            )
            DeliveryChip(
                text = "Per posta",
                selected = deliveryMethod == "PER POSTA",
                onClick = { deliveryMethod = "PER POSTA" },
                modifier = Modifier.weight(1f)
            )
        }

        // Card Mappa solo se consegna "A mano"
        if (deliveryMethod == "A MANO") {
            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = IBuyColors.Surface,
                border = BorderStroke(1.dp, IBuyColors.Border)
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Posizione del ritiro", fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
                        Text("Posizione corrente", fontSize = 12.sp, color = IBuyColors.SageDark, fontWeight = FontWeight.Medium)
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .background(IBuyColors.SageLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = IBuyColors.SageDark, modifier = Modifier.size(36.dp))
                    }
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = IBuyColors.SageDark, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("La tua posizione", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = IBuyColors.TextPrimary)
                            Text("Coordinate rilevate dal GPS", fontSize = 12.sp, color = IBuyColors.TextSecondary)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onSellingClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            Text("Pubblica inserzione", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun DeliveryChip(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) IBuyColors.SageLight else IBuyColors.Surface,
        border = BorderStroke(1.dp, if (selected) IBuyColors.SageDark else IBuyColors.Border)
    ) {
        Box(
            modifier = Modifier.padding(vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontWeight = FontWeight.SemiBold,
                color = if (selected) IBuyColors.SageDark else IBuyColors.TextPrimary
            )
        }
    }
}

@Composable
private fun FormLabel(label: String, hint: String? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = IBuyColors.TextPrimary)
        if (hint != null) {
            Text(hint, fontSize = 11.sp, color = IBuyColors.TextSecondary)
        }
    }
}

@Composable
private fun MockInputBox(placeholder: String, minHeight: androidx.compose.ui.unit.Dp = 48.dp) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = minHeight),
        shape = RoundedCornerShape(12.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Text(
            text = placeholder,
            color = IBuyColors.TextSecondary,
            fontSize = 14.sp,
            modifier = Modifier.padding(14.dp)
        )
    }
}