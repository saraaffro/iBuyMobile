package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.local.ListingEntity
import com.example.myapplication.ui.theme.IBuyColors
import com.example.myapplication.view.PickupMap
import java.util.Locale

@Composable
fun ProductDetailScreen(
    product: ListingEntity,
    onBackClick: () -> Unit,
    onBuyClick: () -> Unit = {},
    onModifyProfileClick: () -> Unit,
    canBuy: Boolean = false
) {
    val isPickup = product.deliveryMethod.equals("pickup", ignoreCase = true)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(IBuyColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // TOP BAR
        Surface(
            shape = RoundedCornerShape(50),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border),
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .clickable(onClick = onBackClick)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Indietro",
                    tint = IBuyColors.SageDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Indietro",
                    color = IBuyColors.SageDark,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // IMMAGINE
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            shape = RoundedCornerShape(20.dp),
            color = IBuyColors.SageLight,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(IBuyColors.Surface.copy(alpha = 0.7f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Image,
                        contentDescription = product.title,
                        tint = IBuyColors.SageDark,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // INTESTAZIONE PRODOTTO
        Surface(
            shape = RoundedCornerShape(50),
            color = IBuyColors.SageLight
        ) {
            Text(
                text = product.category.uppercase(),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = IBuyColors.SageDark,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = product.title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = IBuyColors.TextPrimary,
            lineHeight = 30.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = String.format(Locale.ITALY, "€ %.2f", product.price),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = IBuyColors.SageDark
        )

        Spacer(modifier = Modifier.height(18.dp))

        // DESCRIZIONE
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Descrizione",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = IBuyColors.TextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = product.description.orEmpty().ifBlank { "Nessuna descrizione fornita." },
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = IBuyColors.TextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // CONSEGNA + MAPPA
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = IBuyColors.Surface,
            border = BorderStroke(1.dp, IBuyColors.Border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(IBuyColors.SageLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPickup) Icons.Rounded.LocationOn else Icons.Rounded.LocalShipping,
                                contentDescription = null,
                                tint = IBuyColors.SageDark,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Modalità di consegna",
                                fontSize = 11.sp,
                                color = IBuyColors.TextSecondary
                            )
                            Text(
                                text = if (isPickup) "Ritiro a mano" else "Spedizione per posta",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = IBuyColors.TextPrimary
                            )
                        }
                    }
                }

                if (isPickup && product.deliveryLatitude != null && product.deliveryLongitude != null) {
                    Spacer(modifier = Modifier.height(14.dp))
                    PickupMap(
                        latitude = product.deliveryLatitude,
                        longitude = product.deliveryLongitude,
                        markerTitle = product.title
                    )
                }
            }
        }

        // AVVISO PREREQUISITI ACQUIRENTE
        if (!canBuy) {
            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onModifyProfileClick),
                shape = RoundedCornerShape(16.dp),
                color = IBuyColors.WarningBg
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = IBuyColors.WarningText,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Profilo acquirente incompleto",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = IBuyColors.WarningText
                        )
                        Button(
                            onClick = onModifyProfileClick,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = IBuyColors.WarningText,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = "Completa profilo",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }


        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBuyClick,
            enabled = canBuy,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IBuyColors.SageDark)
        ) {
            Text(
                text = "Acquista ora",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}