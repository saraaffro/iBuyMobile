package com.example.myapplication.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import com.example.myapplication.ui.theme.IBuyColors
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.annotation.generated.PointAnnotation
import com.mapbox.maps.extension.compose.annotation.rememberIconImage

@Composable
fun PickupMap(
    latitude: Double,
    longitude: Double,
    markerTitle: String = "",
    modifier: Modifier = Modifier
) {
    // Attenzione: Mapbox usa (longitudine, latitudine)
    val pickupPoint = Point.fromLngLat(longitude, latitude)

    val mapViewportState = rememberMapViewportState {
        setCameraOptions {
            center(pickupPoint)
            zoom(15.0)
        }
    }

    // Ricentra la mappa se in SellScreen l'utente aggiorna la posizione corrente
    LaunchedEffect(latitude, longitude) {
        mapViewportState.setCameraOptions {
            center(Point.fromLngLat(longitude, latitude))
            zoom(15.0)
        }
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, IBuyColors.Border)
    ) {
        MapboxMap(
            modifier = Modifier.fillMaxSize(),
            mapViewportState = mapViewportState
        ) {
            val marker = rememberIconImage(
                key = R.drawable.position_marker,
                painter = painterResource(R.drawable.position_marker)
            )
            PointAnnotation(point = pickupPoint) {
                iconImage = marker
            }
        }
    }
}