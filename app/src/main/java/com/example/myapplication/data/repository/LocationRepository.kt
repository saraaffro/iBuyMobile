package com.example.myapplication.data.repository

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.util.Log
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.tasks.await

class LocationRepository(private val context: Context) {

    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(context)

    fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    // calcolo singolo della posizione corrente
    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): Location? {
        if (!hasLocationPermission()) {
            Log.d("LOCATIONREPOSITORY", "Permesso ACCESS_FINE_LOCATION non concesso")
            return null
        }

        return try {
            val task = fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                CancellationTokenSource().token
            )
            val location = task.await()
            Log.d(
                "LOCATIONREPOSITORY",
                "Posizione corrente: lat=${location?.latitude}, lon=${location?.longitude}"
            )
            location
        } catch (e: Exception) {
            Log.e("LOCATIONREPOSITORY", "Errore calcolo posizione: ${e.message}")
            null
        }
    }
}