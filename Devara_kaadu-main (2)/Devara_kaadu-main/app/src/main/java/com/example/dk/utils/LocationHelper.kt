package com.example.dk.utils

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.*

class LocationHelper(
    private val context: Context
) {

    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    fun getLocation(
        onLocationReceived: (Double, Double) -> Unit
    ) {

        fusedLocationClient.lastLocation.addOnSuccessListener {

            it?.let { location ->

                onLocationReceived(
                    location.latitude,
                    location.longitude
                )
            }
        }
    }
}