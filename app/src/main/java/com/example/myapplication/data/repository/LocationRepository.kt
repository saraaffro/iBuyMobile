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
import android.location.Address
import android.location.Geocoder
import android.os.Build
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.coroutines.resume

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

    // trasforma latitudine e longitudine in un indirizzo leggibile
    suspend fun getAddressFromCoordinates(latitude: Double, longitude: Double): String? {
        if (!Geocoder.isPresent()) {
            Log.w("LOCATIONREPOSITORY", "Geocoder non disponibile su questo dispositivo")
            return null
        }

        val geocoder = Geocoder(context, Locale.ITALY)

        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                suspendCancellableCoroutine { continuation ->
                    geocoder.getFromLocation(
                        latitude,
                        longitude,
                        1,
                        object : Geocoder.GeocodeListener {
                            override fun onGeocode(addresses: MutableList<Address>) {
                                val formatted = addresses.firstOrNull()?.let { formatAddress(it) }
                                if (continuation.isActive) {
                                    continuation.resume(formatted)
                                }
                            }

                            override fun onError(errorMessage: String?) {
                                Log.e("LOCATIONREPOSITORY", "Errore Geocoder: $errorMessage")
                                if (continuation.isActive) {
                                    continuation.resume(null)
                                }
                            }
                        }
                    )
                }
            } else {
                withContext(Dispatchers.IO) {
                    @Suppress("DEPRECATION")
                    val addresses = geocoder.getFromLocation(latitude, longitude, 1)
                    addresses?.firstOrNull()?.let { formatAddress(it) }
                }
            }
        } catch (e: Exception) {
            Log.e("LOCATIONREPOSITORY", "Eccezione reverse geocoding: ${e.message}")
            null
        }
    }

    private fun formatAddress(address: Address): String? {
        val fullLine = address.getAddressLine(0)
        if (!fullLine.isNullOrBlank()) return fullLine

        val street = listOfNotNull(address.thoroughfare, address.subThoroughfare)
            .joinToString(" ")
            .takeIf { it.isNotBlank() }
        val city = listOfNotNull(address.postalCode, address.locality)
            .joinToString(" ")
            .takeIf { it.isNotBlank() }

        return listOfNotNull(street, city, address.countryName)
            .joinToString(", ")
            .takeIf { it.isNotBlank() }
    }
}