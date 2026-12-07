package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.ui.theme.IBuyColors.Background

@Composable
fun ProfileScreen(
    onEditClick: () -> Unit,
    onMyProductsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Profilo", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = IBuyColors.TextPrimary)
            Text(
                text = "Modifica",
                color = IBuyColors.SageDark,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable(onClick = onEditClick)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Card utente
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = IBuyColors.SageLight
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("GB", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = IBuyColors.SageDark)
                Spacer(modifier = Modifier.width(20.dp))
                Column {
                    Text("Giulia Bianchi", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
                    Text("+39 333 1234567", fontSize = 13.sp, color = IBuyColors.TextSecondary)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ProfileSectionCard(
            title = "Dati personali",
            rows = listOf("Nome" to "Giulia", "Cognome" to "Bianchi", "Cellulare" to "+39 333 1234567")
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileSectionCard(
            title = "Pagamento e accredito",
            rows = listOf("Carta di credito" to "•••• 4821", "IBAN" to "IT00A12345")
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileSectionCard(
            title = "Indirizzo di spedizione",
            rows = listOf("Indirizzo" to "Via Roma 12, 20100 Milano (MI), Italia")
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileSectionCard(
            title = "Condizioni d'uso",
            rows = listOf("Condizioni del venditore" to "Accettate", "Condizioni del compratore" to "Da accettare")
        )

        Spacer(modifier = Modifier.height(12.dp))

        // I miei prodotti
        Text("I miei prodotti", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = IBuyColors.TextPrimary)
        Spacer(modifier = Modifier.height(6.dp))
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onMyProductsClick),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Gestisci i tuoi prodotti", fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
                    Text("Visualizza annunci in vendita e venduti", fontSize = 12.sp, color = IBuyColors.TextSecondary)
                }
                Text("Apri", color = IBuyColors.SageDark, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun ProfileSectionCard(title: String, rows: List<Pair<String, String>>) {
    Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = IBuyColors.TextPrimary)
    Spacer(modifier = Modifier.height(6.dp))
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            rows.forEachIndexed { index, (label, value) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(label, color = IBuyColors.TextSecondary, fontSize = 14.sp)
                    Text(value, color = IBuyColors.TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                }
                if (index < rows.lastIndex) {
                    HorizontalDivider(color = IBuyColors.Border)
                }
            }
        }
    }
}