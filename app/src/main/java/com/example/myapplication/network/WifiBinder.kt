package com.example.myapplication.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.util.Log

class WifiBinder(context: Context) {

    private val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    private var callback: ConnectivityManager.NetworkCallback? = null

    fun bind() {
        val request = NetworkRequest.Builder()
            .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
            .removeCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()
        val cb = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) {
                Log.d("WifiBinder", "available $network")
                current = network
                cm.bindProcessToNetwork(network)
            }

            override fun onLost(network: Network) {
                Log.d("WifiBinder", "lost $network")
                if (current == network) {
                    current = null
                    cm.bindProcessToNetwork(null)
                }
            }
        }
        callback = cb
        cm.requestNetwork(request, cb)
    }

    fun unbind() {
        callback?.let { runCatching { cm.unregisterNetworkCallback(it) } }
        callback = null
        current = null
        cm.bindProcessToNetwork(null)
    }

    companion object {
        @Volatile
        var current: Network? = null
    }
}