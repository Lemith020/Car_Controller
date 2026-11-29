# 🚗 ESP8266 4WD Wi-Fi RC Car & Android Controller

A full-stack IoT robotics project featuring a **4-Wheel Drive (4WD) Skid-Steer RC Car** powered by an **ESP8266 (NodeMCU)** and controlled via a custom **Android Studio (Kotlin & Jetpack Compose)** mobile application over a local Wi-Fi Access Point.

---

## ✨ Features

* **4WD Skid-Steer & In-Place Rotation:** Supports forward, reverse, and zero-radius tank turns (`Spin Left` / `Spin Right`) by counter-rotating left and right wheel pairs.
* **Smooth PWM Throttle Control:** Vertical scrollable accelerator slider (`0%–100%`) mapped to motor-safe PWM values (`80–255`) to prevent motor stalling at low speeds.
* **Active Electronic Braking:** Instant motor locking (`IN1–IN4 HIGH`) with automatic brake light activation upon throttle release or brake pedal press.
* **Vehicle Lighting & Audio System:**
  * Toggleable front **Headlights**
  * Non-blocking (`millis()`) blinking **Left & Right Turn Signals** during rotation
  * Automatic **Brake Lights**
  * Momentary **Horn (Buzzer)**
* **Safety Failsafe:** Automatically stops all motors and resets active outputs if the Wi-Fi connection drops for more than `700ms`.
* **Custom Android Cockpit UI:** Landscape multi-touch interface built with Kotlin, Jetpack Compose, and MVVM (`ControllerViewModel`).

---

## 🛠️ Hardware Components

* **Microcontroller:** ESP8266 NodeMCU (ESP-12E)
* **Motor Driver:** L298N Dual H-Bridge Motor Driver
* **Chassis & Motors:** 4WD Robot Car Chassis with 4x DC Gear Motors
* **Indicators & Audio:**
  * 2x Headlight LEDs + 330Ω Resistors
  * 2x Signal Indicator LEDs (Left & Right) + 330Ω Resistors
  * 1x Brake Light LED + 330Ω Resistor
  * 1x Active 3.3V/5V Piezo Buzzer
* **Power Supply:** Li-ion / LiPo Battery Pack (7.4V–11.1V)

---
