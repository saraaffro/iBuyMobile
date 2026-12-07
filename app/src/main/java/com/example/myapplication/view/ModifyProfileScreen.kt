package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun ModifyProfileScreen(onBackClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "< Torna indietro",
            color = IBuyColors.SageDark,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .clickable(onClick = onBackClick)
                .padding(vertical = 8.dp)
        )

        Text("Modifica profilo", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = IBuyColors.TextPrimary)

        Spacer(modifier = Modifier.height(16.dp))

        // Card immagine profilo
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
                    Text("Immagine profilo", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
                    Text("Cambia immagine", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = IBuyColors.SageDark)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Dati personali
        EditSectionCard("Dati personali") {
            EditField("Nome (max 15)", "Giulia")
            EditField("Cognome (max 15)", "Bianchi")
            EditField("Cellulare", "+39 333 1234567")
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Pagamento e accredito
        EditSectionCard("Pagamento e accredito") {
            EditField("Numero carta (4 cifre)", "4821")
            EditField("Intestatario carta", "Giulia Bianchi")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.weight(1f)) { EditField("Scadenza (MM/AA)", "08/28") }
                Box(modifier = Modifier.weight(1f)) { EditField("CVV (3 cifre)", "123") }
            }
            HorizontalDivider(color = IBuyColors.Border, modifier = Modifier.padding(vertical = 8.dp))
            EditField("IBAN (10 caratteri)", "IT00A12345")
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Indirizzo di spedizione
        EditSectionCard("Indirizzo di spedizione") {
            EditField("Via", "Via Roma 12")
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(modifier = Modifier.weight(1f)) { EditField("CAP", "20100") }
                Box(modifier = Modifier.weight(1f)) { EditField("Provincia", "MI") }
            }
            EditField("Città", "Milano")
            EditField("Stato", "Italia")
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Condizioni d'uso
        EditSectionCard("Condizioni d'uso") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Condizioni del venditore", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = IBuyColors.TextPrimary)
                    Text("Accettate", fontSize = 12.sp, color = IBuyColors.TextSecondary)
                }
                Text("Visualizza", color = IBuyColors.SageDark, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            }
            HorizontalDivider(color = IBuyColors.Border, modifier = Modifier.padding(vertical = 8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Condizioni del compratore", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = IBuyColors.TextPrimary)
                    Text("Da accettare", fontSize = 12.sp, color = IBuyColors.TextSecondary)
                }
                Text("Visualizza", color = IBuyColors.SageDark, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            Text("Salva modifiche", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun EditSectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun EditField(label: String, value: String) {
    Column(modifier = Modifier.padding(bottom = 10.dp)) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
        Spacer(modifier = Modifier.height(4.dp))
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            color = IBuyColors.Background,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Text(
                text = value,
                fontSize = 14.sp,
                color = IBuyColors.TextPrimary,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
            )
        }
    }
}