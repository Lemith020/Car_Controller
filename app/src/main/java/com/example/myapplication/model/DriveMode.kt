package com.example.myapplication.model

enum class DriveMode(val code: Char, val label: String) {
    STOP('S', "STOP"),
    FORWARD('F', "FORWARD"),
    REVERSE('V', "REVERSE"),
    SPIN_LEFT('L', "SPIN LEFT"),
    SPIN_RIGHT('R', "SPIN RIGHT"),
    BRAKE('B', "BRAKE")
}