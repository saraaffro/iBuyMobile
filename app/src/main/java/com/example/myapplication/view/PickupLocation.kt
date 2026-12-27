package com.example.myapplication.view


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.CircularProgressIndicator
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
fun PickupLocation(
    latitude: Double?,
    longitude: Double?,
    isLoading: Boolean,
    error: String?,
    onRequestLocation: () -> Unit
) {
    val hasLocation = latitude != null && longitude != null

    val badgeText = when {
        isLoading -> "Rilevamento..."
        hasLocation -> "GPS attivo"
        else -> "GPS richiesto"
    }
    val badgeBg = if (hasLocation || isLoading) IBuyColors.SageLight else IBuyColors.WarningBg
    val badgeColor = if (hasLocation || isLoading) IBuyColors.SageDark else IBuyColors.WarningText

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
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Posizione del ritiro",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = IBuyColors.TextPrimary
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = badgeBg
                ) {
                    Text(
                        text = badgeText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = badgeColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .background(IBuyColors.SageLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(
                                color = IBuyColors.SageDark,
                                modifier = Modifier.size(28.dp),
                                strokeWidth = 2.5.dp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Calcolo posizione corrente...",
                                fontSize = 12.sp,
                                color = IBuyColors.TextSecondary
                            )
                        }
                    }
                }

                latitude != null && longitude != null -> {
                    Box(modifier = Modifier.padding(horizontal = 12.dp)) {
                        PickupMap(
                            latitude = latitude,
                            longitude = longitude,
                            markerTitle = "Posizione del ritiro"
                        )
                    }
                }

                else -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(IBuyColors.WarningBg)
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Warning,
                                contentDescription = null,
                                tint = IBuyColors.WarningText,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = error ?: "Consenti la posizione per impostare il luogo di ritiro.",
                                fontSize = 12.sp,
                                color = IBuyColors.WarningText
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MyLocation,
                        contentDescription = null,
                        tint = IBuyColors.SageDark,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "La tua posizione corrente",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            color = IBuyColors.TextPrimary
                        )
                        Text(
                            text = "Le coordinate verranno salvate con l'annuncio",
                            fontSize = 12.sp,
                            color = IBuyColors.TextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = IBuyColors.SageLight,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(enabled = !isLoading, onClick = onRequestLocation)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Aggiorna posizione",
                            tint = IBuyColors.SageDark,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (hasLocation) "Aggiorna" else "Rileva",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IBuyColors.SageDark
                        )
                    }
                }
            }
        }
    }
}