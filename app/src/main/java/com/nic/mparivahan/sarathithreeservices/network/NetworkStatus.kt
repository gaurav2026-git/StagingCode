package com.nic.mparivahan.Sarathithreeservices.network

import android.content.Context
import android.net.ConnectivityManager

@Suppress("DEPRECATION")
class NetworkStatus {

    companion object{
        fun networkAvailable(app: Context): Boolean{
            val connectivityManager = app.getSystemService(Context.CONNECTIVITY_SERVICE)
                    as ConnectivityManager
            val networkInfo = connectivityManager.activeNetworkInfo
            return networkInfo?.isConnectedOrConnecting ?: false
        }
    }
}