package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.CarState
import com.example.myapplication.model.DriveMode
import com.example.myapplication.network.CarClient
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

class ControllerViewModel(app: Application) : AndroidViewModel(app) {

    private val client = CarClient(app)
    private val _state = MutableStateFlow(CarState())
    val state: StateFlow<CarState> = _state.asStateFlow()
    private val trigger = Channel<Unit>(Channel.CONFLATED)

    private var direction = DriveMode.STOP
    private var braking = false

    init {
        viewModelScope.launch {
            while (isActive) {
                val ok = client.send(_state.value)
                _state.update { it.copy(connected = ok) }
                delay(80)
                withTimeoutOrNull(400) { trigger.receive() }
            }
        }
    }

    private fun poke() {
        trigger.trySend(Unit)
    }

    private fun refreshMode() {
        val m = if (braking) DriveMode.BRAKE else direction
        _state.update { it.copy(mode = m) }
        poke()
    }

    fun pressDirection(mode: DriveMode) {
        direction = mode
        refreshMode()
    }

    fun releaseDirection() {
        direction = DriveMode.STOP
        refreshMode()
    }

    fun setBrake(on: Boolean) {
        braking = on
        refreshMode()
    }

    fun setThrottle(value: Int) {
        _state.update { it.copy(throttle = value.coerceIn(0, 100)) }
        poke()
    }

    fun toggleHeadlight() {
        _state.update { it.copy(headlight = !it.headlight) }
        poke()
    }

    fun setHorn(on: Boolean) {
        _state.update { it.copy(horn = on) }
        poke()
    }
}