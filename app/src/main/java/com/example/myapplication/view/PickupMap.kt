package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.IBuyColors

@Composable
fun PickupMap(
    latitude: Double,
    longitude: Double,
    markerTitle: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp),
        shape = RoundedCornerShape(14.dp),
        color = IBuyColors.SageLight,
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // linee stradali stilizzate sullo sfondo
            Canvas(modifier = Modifier.fillMaxSize()) {
                val roadColor = Color.White.copy(alpha = 0.65f)
                drawLine(
                    color = roadColor,
                    start = Offset(0f, size.height * 0.35f),
                    end = Offset(size.width, size.height * 0.65f),
                    strokeWidth = 10.dp.toPx()
                )
                drawLine(
                    color = roadColor,
                    start = Offset(size.width * 0.32f, 0f),
                    end = Offset(size.width * 0.58f, size.height),
                    strokeWidth = 8.dp.toPx()
                )
                drawLine(
                    color = roadColor,
                    start = Offset(size.width * 0.72f, 0f),
                    end = Offset(size.width * 0.65f, size.height),
                    strokeWidth = 5.dp.toPx()
                )
            }

            // pin centrale
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .clip(CircleShape)
                    .background(IBuyColors.SageDark.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(IBuyColors.SageDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = markerTitle,
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}