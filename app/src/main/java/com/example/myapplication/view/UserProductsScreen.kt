package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun UserProductsScreen(
    onBackProfileClick: () -> Unit,
    onProductClick: () -> Unit
) {
    var selectedTab by remember { mutableStateOf("IN_VENDITA") }

    val forSale = listOf(Triple("Set da tè", "32,00 €", "Attualmente in vendita"))
    val sold = listOf(Triple("Zaino trekking", "55,00 €", "Venduto il 02/12/2026"))

    val displayedList = if (selectedTab == "IN_VENDITA") forSale else sold

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .padding(16.dp)
    ) {
        Text(
            text = "< Torna al profilo",
            color = IBuyColors.SageDark,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .clickable(onClick = onBackProfileClick)
                .padding(vertical = 8.dp)
        )

        Text("I miei prodotti", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = IBuyColors.TextPrimary)

        Spacer(modifier = Modifier.height(16.dp))

        // Selettore In vendita / Venduti
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(IBuyColors.SageLight)
                .padding(4.dp)
        ) {
            TabPill(
                text = "In vendita",
                selected = selectedTab == "IN_VENDITA",
                onClick = { selectedTab = "IN_VENDITA" },
                modifier = Modifier.weight(1f)
            )
            TabPill(
                text = "Venduti",
                selected = selectedTab == "VENDUTI",
                onClick = { selectedTab = "VENDUTI" },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(displayedList) { (title, price, status) ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onProductClick),
                    shape = RoundedCornerShape(16.dp),
                    color = IBuyColors.Surface,
                    border = BorderStroke(1.dp, IBuyColors.Border)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(84.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(IBuyColors.SageLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Image, contentDescription = null, tint = IBuyColors.SageDark)
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(title, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(price, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = IBuyColors.SageDark)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(status, fontSize = 12.sp, color = IBuyColors.TextSecondary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabPill(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) IBuyColors.Surface else IBuyColors.SageLight)
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) IBuyColors.SageDark else IBuyColors.TextSecondary
        )
    }
}