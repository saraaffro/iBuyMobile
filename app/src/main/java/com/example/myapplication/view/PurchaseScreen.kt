package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.data.remote.Purchase
import com.example.myapplication.ui.theme.IBuyColors
import java.util.Locale

@Composable
fun PurchaseScreen(
    product: ListingEntity,
    purchase: Purchase,
    shippingAddressText: String,
    pickupAddress: String? = null,
    isAddressLoading: Boolean = false,
    onBackHomeClick: () -> Unit
) {
    val isPickup = product.deliveryMethod.equals("pickup", ignoreCase = true)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // Badge di conferma
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(IBuyColors.SageLight),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(IBuyColors.SageDark),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = "Acquisto completato",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Acquisto completato!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = IBuyColors.TextPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Ecco il riepilogo del tuo ordine.",
            fontSize = 14.sp,
            color = IBuyColors.TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        // RIEPILOGO PRODOTTO
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Prodotto acquistato",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = IBuyColors.TextSecondary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = IBuyColors.TextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = String.format(Locale.ITALY, "€ %.2f", product.price),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = IBuyColors.SageDark
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // DETTAGLI CONSEGNA (A MANO OPPURE PER POSTA)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                if (isPickup) {
                    // Ritiro a mano: telefono venditore + posizione sulla mappa
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.LocationOn,
                            contentDescription = null,
                            tint = IBuyColors.SageDark,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Ritiro a mano",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = IBuyColors.TextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Numero di cellulare del venditore (visibile SOLO qui come da specifica)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = IBuyColors.SageLight
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Phone,
                                contentDescription = null,
                                tint = IBuyColors.SageDark,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Contatta il venditore per l'appuntamento",
                                    fontSize = 12.sp,
                                    color = IBuyColors.TextSecondary
                                )
                                Text(
                                    text = purchase.sellerPhoneNumber.orEmpty().ifBlank { "Numero non disponibile" },
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = IBuyColors.SageDark
                                )
                            }
                        }
                    }

                    if (product.deliveryLatitude != null && product.deliveryLongitude != null) {
                        Spacer(modifier = Modifier.height(14.dp))
                        HorizontalDivider(color = IBuyColors.Border)
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Indirizzo di ritiro",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IBuyColors.TextSecondary
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        val pickupAddressText = when {
                            isAddressLoading -> "Ricerca indirizzo in corso..."
                            !pickupAddress.isNullOrBlank() -> pickupAddress
                            else -> String.format(
                                Locale.ITALY,
                                "Coordinate: %.5f, %.5f",
                                product.deliveryLatitude,
                                product.deliveryLongitude
                            )
                        }

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = IBuyColors.SageLight
                        ) {
                            Text(
                                text = pickupAddressText,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = IBuyColors.TextPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                } else {
                    // Spedizione per posta: indirizzo dell'acquirente
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.LocalShipping,
                            contentDescription = null,
                            tint = IBuyColors.SageDark,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Spedizione per posta",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = IBuyColors.TextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Il prodotto verrà spedito al seguente indirizzo:",
                        fontSize = 12.sp,
                        color = IBuyColors.TextSecondary
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = IBuyColors.SageLight
                    ) {
                        Text(
                            text = shippingAddressText.ifBlank { "Indirizzo salvato nel profilo" },
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IBuyColors.TextPrimary,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBackHomeClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            Text(
                text = "Torna alla Vetrina",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

