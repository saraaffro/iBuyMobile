package com.example.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.viewmodel.ProfileViewModel

@Composable
fun UserProductsScreen(
    profileViewModel: ProfileViewModel,
    onBackProfileClick: () -> Unit,
    onProductClick: (ListingEntity) -> Unit
) {
    var selectedTab by remember { mutableStateOf("IN_VENDITA") }

    val isLoading = profileViewModel.isLoadingMyProducts
    val displayedIds = if (selectedTab == "IN_VENDITA") {
        profileViewModel.myActiveIds
    } else {
        profileViewModel.mySoldIds
    }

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

        Text(
            text = "I miei prodotti",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = IBuyColors.TextPrimary
        )

        Spacer(modifier = Modifier.height(16.dp))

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

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = IBuyColors.SageDark)
                }
            }

            // lista vuota nel tab selezionato
            displayedIds.isEmpty() -> {
                val emptyText = if (selectedTab == "IN_VENDITA") {
                    "Non hai ancora prodotti in vendita"
                } else {
                    "Non hai ancora prodotti venduti"
                }

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
                ) {
                    Text(
                        text = emptyText,
                        fontSize = 15.sp,
                        color = IBuyColors.TextSecondary
                    )
                    Button(
                        onClick = { profileViewModel.loadMyProducts() },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
                    ) {
                        Text("Ricarica")
                    }
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = displayedIds,
                        key = { id -> id }
                    ) { listingId ->
                        ProductCardItem(
                            listingId = listingId,
                            createViewModel = { profileViewModel.createItemViewModel(listingId) },
                            onProductClick = onProductClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabPill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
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