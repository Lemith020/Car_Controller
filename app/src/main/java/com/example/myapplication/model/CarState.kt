package com.example.myapplication.model

data class CarState(
    val mode: DriveMode = DriveMode.STOP,
    val throttle: Int = 0,
    val headlight: Boolean = false,
    val horn: Boolean = false,
    val connected: Boolean = false
)