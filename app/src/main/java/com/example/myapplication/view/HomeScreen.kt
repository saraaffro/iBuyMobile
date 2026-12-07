package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Product
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.ui.theme.IBuyColors.Surface
import com.example.myapplication.view.ProductScreen

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun HomeScreen(onProductClick: () -> Unit) {
    var showFilters by remember { mutableStateOf(false) }
    val mockProducts = listOf(
        "Lampada in ceramica" to "68,00 €",
        "Borsa vintage" to "45,00 €",
        "Set da tè" to "32,00 €"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .padding(16.dp)
    ) {
        Text(
            text = "Vetrina",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = IBuyColors.TextPrimary
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Barra di ricerca + pulsante filtri
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(IBuyColors.Surface)
                .border(1.dp, IBuyColors.Border, RoundedCornerShape(14.dp))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, contentDescription = null, tint = IBuyColors.TextSecondary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Cerca titolo o descrizione",
                color = IBuyColors.TextSecondary,
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(IBuyColors.SageDark)
                    .clickable { showFilters = true },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Tune, contentDescription = "Filtri", tint = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "${mockProducts.size} prodotti disponibili",
            fontSize = 12.sp,
            color = IBuyColors.TextSecondary
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(mockProducts) { (title, price) ->
                ProductCard(title = title, price = price, onClick = onProductClick)
            }
        }
    }
    if (showFilters) {
        var selectedCategory by remember { mutableStateOf("Tutte le categorie") }
        var selectedDelivery by remember { mutableStateOf("Qualsiasi") }
        val distanceThresholds = listOf(5, 10, 25, 50, 100)
        var distanceIndex by remember { mutableStateOf(1f) }

        ModalBottomSheet(
            onDismissRequest = { showFilters = false },
            containerColor = IBuyColors.Background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .padding(bottom = 24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Filtri", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = IBuyColors.TextPrimary)
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Chiudi",
                        tint = IBuyColors.TextPrimary,
                        modifier = Modifier.clickable { showFilters = false }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                FilterDropdown(
                    label = "Categoria",
                    options = listOf("Tutte le categorie", "Casa", "Moda", "Tecnologia", "Sport"),
                    selectedOption = selectedCategory,
                    onOptionSelected = { selectedCategory = it }
                )

                Spacer(modifier = Modifier.height(14.dp))

                FilterDropdown(
                    label = "Modalità di consegna",
                    options = listOf("Qualsiasi", "Consegna a mano", "Spedizione"),
                    selectedOption = selectedDelivery,
                    onOptionSelected = { selectedDelivery = it }
                )

                // Slider Distanza massima (solo se "Consegna a mano")
                if (selectedDelivery == "Consegna a mano") {
                    Spacer(modifier = Modifier.height(16.dp))
                    val currentKm = distanceThresholds[distanceIndex.toInt()]

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Distanza massima",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IBuyColors.TextPrimary
                        )
                        Text(
                            text = "$currentKm km",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = IBuyColors.SageDark
                        )
                    }

                    Slider(
                        value = distanceIndex,
                        onValueChange = { distanceIndex = it },
                        valueRange = 0f..(distanceThresholds.lastIndex.toFloat()),
                        steps = distanceThresholds.size - 2, // Scatti esatti sulle soglie
                        colors = SliderDefaults.colors(
                            thumbColor = IBuyColors.SageDark,
                            activeTrackColor = IBuyColors.SageDark,
                            inactiveTrackColor = IBuyColors.SageLight
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${distanceThresholds.first()} km", fontSize = 11.sp, color = IBuyColors.TextSecondary)
                        Text("${distanceThresholds.last()} km", fontSize = 11.sp, color = IBuyColors.TextSecondary)
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = { showFilters = false },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
                ) {
                    Text("Applica filtri", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun ProductCard(title: String, price: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Segnaposto immagine prodotto
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(IBuyColors.SageLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Image, contentDescription = null, tint = IBuyColors.SageDark)
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.height(90.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = IBuyColors.TextPrimary
                )
                Text(
                    text = price,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = IBuyColors.SageDark
                )
            }
        }
    }
}
@Composable
private fun FilterDropdown(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Text(label, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = IBuyColors.TextPrimary)
    Spacer(modifier = Modifier.height(6.dp))

    Box(modifier = Modifier.fillMaxWidth()) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true },
            shape = RoundedCornerShape(12.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(selectedOption, fontSize = 14.sp, color = IBuyColors.TextPrimary)
                Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = IBuyColors.TextSecondary)
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(IBuyColors.Surface)
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option, color = IBuyColors.TextPrimary) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}