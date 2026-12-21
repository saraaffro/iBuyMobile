package com.example.myapplication.view


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.viewmodel.ItemViewModel
import java.util.Locale

@Composable
fun ProductCard(
    product: ListingEntity,
    onProductClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isPickup = product.deliveryMethod.equals("pickup", ignoreCase = true)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onProductClick),
        shape = RoundedCornerShape(16.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Box Immagine
            Box(
                modifier = Modifier
                    .size(88.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(IBuyColors.SageLight),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Image,
                    contentDescription = product.title,
                    tint = IBuyColors.SageDark,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Categoria
                Text(
                    text = product.category.uppercase(),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = IBuyColors.SageDark
                )

                // Titolo
                Text(
                    text = product.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = IBuyColors.TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                // prezzo + consegna
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = String.format(Locale.ITALY, "€ %.2f", product.price),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = IBuyColors.TextPrimary
                    )

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = IBuyColors.Background,
                        border = BorderStroke(1.dp, IBuyColors.Border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (isPickup) Icons.Rounded.LocationOn else Icons.Rounded.LocalShipping,
                                contentDescription = null,
                                tint = IBuyColors.SageDark,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (isPickup) "A mano" else "Posta",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = IBuyColors.TextSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

/*
  gestisce il caricamento di un singolo prodotto a partire dal suo ID
 */
@Composable
fun ProductCardItem(
    listingId: Int,
    createViewModel: () -> ItemViewModel,
    onProductClick: (ListingEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    // recupera il ViewModel dedicato a questo specifico ID
    val itemViewModel: ItemViewModel = viewModel(
        key = "listing_$listingId",
        initializer = { createViewModel() }
    )

    val isLoading = itemViewModel.isLoading
    val product = itemViewModel.product

    when {
        // mentre questa singola card sta caricando, mostro un segnaposto vuoto
        isLoading -> {
            ProductCardPlaceholder(modifier = modifier)
        }

        product != null -> {
            ProductCard(
                product = product,
                onProductClick = { onProductClick(product) },
                modifier = modifier
            )
        }
    }
}

/**
 mostro mentre il singolo prodotto viene caricato dalla rete o da Room
 */
@Composable
private fun ProductCardPlaceholder(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(112.dp),
        shape = RoundedCornerShape(16.dp),
        color = IBuyColors.Surface,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                color = IBuyColors.SageDark,
                modifier = Modifier.size(24.dp),
                strokeWidth = 2.dp
            )
        }
    }
}

