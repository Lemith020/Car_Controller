package com.example.myapplication.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.util.Log
import com.example.myapplication.model.CarState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress

class CarClient(
    context: Context,
    host: String = "192.168.4.1",
    private val port: Int = 4210
) {

    private val cm = context.applicationContext
        .getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    private val address: InetAddress = InetAddress.getByName(host)
    private var socket: DatagramSocket? = null
    private var boundTo: Network? = null

    @Suppress("DEPRECATION")
    private fun wifi(): Network? = WifiBinder.current ?: cm.allNetworks.firstOrNull { n ->
        cm.getNetworkCapabilities(n)?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true
    }

    private fun closeSocket() {
        runCatching { socket?.close() }
        socket = null
        boundTo = null
    }

    suspend fun send(state: CarState): Boolean = withContext(Dispatchers.IO) {
        try {
            val net = wifi()
            if (socket == null || boundTo != net) {
                closeSocket()
                val s = DatagramSocket()
                net?.bindSocket(s)
                s.soTimeout = 400
                socket = s
                boundTo = net
                Log.d("CarClient", "socket network=$net")
            }
            val h = if (state.headlight) 1 else 0
            val k = if (state.horn) 1 else 0
            val data = "${state.mode.code},${state.throttle},$h,$k".toByteArray()
            socket!!.send(DatagramPacket(data, data.size, address, port))
            val buf = ByteArray(16)
            socket!!.receive(DatagramPacket(buf, buf.size))
            true
        } catch (e: Exception) {
            Log.e("CarClient", "Send failed: $e")
            closeSocket()
            false
        }
    }
}