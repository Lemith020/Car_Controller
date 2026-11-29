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

## 📌 ESP8266 Pinout & Wiring

> **Important:** Remove the `ENA` and `ENB` jumper caps on the L298N module and connect `D5` and `D6` to the **outer/front** signal pins only. Connect all component grounds (`GND`) together.

| NodeMCU Pin | GPIO | Connected Component | Function |
| :--- | :--- | :--- | :--- |
| **`D5`** | `GPIO 14` | L298N `ENA` (Outer Pin) | Left Motors Speed (`PWM 0–255`) |
| **`D1`** | `GPIO 5` | L298N `IN1` | Left Motors Direction 1 |
| **`D2`** | `GPIO 4` | L298N `IN2` | Left Motors Direction 2 |
| **`D6`** | `GPIO 12` | L298N `ENB` (Outer Pin) | Right Motors Speed (`PWM 0–255`) |
| **`D7`** | `GPIO 13` | L298N `IN3` | Right Motors Direction 1 |
| **`D3`** | `GPIO 0` | L298N `IN4` | Right Motors Direction 2 |
| **`D0`** | `GPIO 16` | Left Signal LED (via 330Ω) | Left Turn Indicator (Blinking) |
| **`D4`** | `GPIO 2` | Right Signal LED (via 330Ω) | Right Turn Indicator (Blinking) |
| **`D8`** | `GPIO 15` | Brake LED (via 330Ω) | Brake Light Indicator |
| **`RX`** | `GPIO 3` | Piezo Buzzer (`+`) | Horn Audio Output (`FUNCTION_3`) |
| **`TX`** | `GPIO 1` | Headlight LED (via 330Ω) | Front Headlights (`FUNCTION_3`) |
| **`GND`** | — | L298N `GND` + LEDs/Buzzer `(-)` | Common Ground |

*(Note: Temporarily disconnect `RX` and `TX` wires while flashing code to the NodeMCU via USB.)*

---

## 📡 Wi-Fi & HTTP Control API

The ESP8266 creates a standalone Wi-Fi Access Point on boot:

* **SSID:** `ESP4WD_CAR`
* **Password:** `12345678`
* **Base IP:** `http://192.168.4.1`

### Endpoints

* **Control Command:** `GET /ctl?m={mode}&s={speed}&h={headlight}&k={horn}`
  * `m` *(char)*: `F` (Forward), `V` (Reverse), `L` (Spin Left), `R` (Spin Right), `B` (Brake), `S` (Stop/Idle)
  * `s` *(int)*: Throttle percentage `0` to `100`
  * `h` *(int)*: Headlight state (`1` = ON, `0` = OFF)
  * `k` *(int)*: Horn state (`1` = ON, `0` = OFF)
* **Heartbeat Ping:** `GET /ping` — Resets the `700ms` failsafe timer.

---

## 📱 Android App Setup

1. Open the Android project in **Android Studio**.
2. Build and install the APK onto an Android device via USB or Wireless Debugging.
3. Connect your phone's Wi-Fi to **`ESP4WD_CAR`** (Password: `12345678`).
4. Launch the app in **Landscape** mode to drive the car.

---

## 📂 Repository Structure

```text
Car_Controller/
├── app/                  # Android Studio Kotlin & Jetpack Compose source code
├── gradle/               # Gradle wrapper & dependency configurations
├── firmware/             # ESP8266 Arduino (.ino) sketch
└── README.md             # Project documentation
