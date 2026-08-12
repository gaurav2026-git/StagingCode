package com.nic.mparivahan.Dashboard.ui.Home

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Looper
import android.util.Log
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.*

class LocationHelper(private val context: Context) {

    private var fusedLocationProviderClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    private var locationCallback: LocationCallback? = null

    fun startLocationUpdates(onLocationReceived: (Double, Double) -> Unit) {
        // Create the location request
        val locationRequest = LocationRequest.create().apply {
            interval = 60000 // 1 minute
            fastestInterval = 30000 // 30 seconds
            priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        }

        // Check for location permissions
        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            Log.e("LocationHelper", "Permissions not granted")
            return
        }

        // Define the location callback
        locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                super.onLocationResult(locationResult)
                if (locationResult.locations.isNotEmpty()) {
                    for (location in locationResult.locations) {
                        onLocationReceived(location.latitude, location.longitude)
                    }
                } else {
                    Log.d("LocationHelper", "No location available")
                }
            }
        }

        // Request location updates
        fusedLocationProviderClient.requestLocationUpdates(
            locationRequest,
            locationCallback!!,
            Looper.getMainLooper()
        )

        // Optionally, get the last known location
        fusedLocationProviderClient.lastLocation.addOnSuccessListener { location ->
            if (location != null)
            {
                onLocationReceived(location.latitude, location.longitude)
            }
            else
            {
                Log.d("LocationHelper", "Last known location is null")
            }
        }
    }

    fun stopLocationUpdates() {
        locationCallback?.let {
            fusedLocationProviderClient.removeLocationUpdates(it)
            locationCallback = null
            Log.d("LocationHelper", "Location updates stopped")
        }
    }
}
