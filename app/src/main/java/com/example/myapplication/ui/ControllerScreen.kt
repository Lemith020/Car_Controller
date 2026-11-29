package com.example.myapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.components.AccelLabels
import com.example.myapplication.ui.components.AccelSlider
import com.example.myapplication.ui.components.BrakePedal
import com.example.myapplication.ui.components.ConnectionBadge
import com.example.myapplication.ui.components.DirectionPad
import com.example.myapplication.ui.components.StatusBar
import com.example.myapplication.ui.components.ToggleButtons
import com.example.myapplication.model.DriveMode
import com.example.myapplication.ui.theme.Bg
import com.example.myapplication.ui.theme.Panel
import com.example.myapplication.ui.theme.PanelBorder
import com.example.myapplication.ui.theme.TextMain
import com.example.myapplication.viewmodel.ControllerViewModel

@Composable
fun ControllerScreen(viewModel: ControllerViewModel = viewModel()) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Bg)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .padding(horizontal = 20.dp, vertical = 8.dp)
    ) {
        StatusBar(throttle = state.throttle)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                ConnectionBadge(connected = state.connected, modifier = Modifier.padding(top = 8.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    DirectionPad(
                        active = state.mode,
                        onPress = viewModel::pressDirection,
                        onRelease = viewModel::releaseDirection
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ToggleButtons(
                    headlight = state.headlight,
                    horn = state.horn,
                    onHeadlight = viewModel::toggleHeadlight,
                    onHorn = viewModel::setHorn,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    ModeChip(state.mode.label)
                }
            }

            Row(
                modifier = Modifier.fillMaxHeight(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BrakePedal(
                    pressed = state.mode == DriveMode.BRAKE,
                    onPress = { viewModel.setBrake(true) },
                    onRelease = { viewModel.setBrake(false) },
                    modifier = Modifier
                        .align(Alignment.Bottom)
                        .width(96.dp)
                        .fillMaxHeight(0.6f)
                )
                AccelLabels(modifier = Modifier.fillMaxHeight())
                AccelSlider(
                    value = state.throttle,
                    onChange = viewModel::setThrottle,
                    modifier = Modifier.fillMaxHeight()
                )
            }
        }
    }
}

@Composable
private fun ModeChip(label: String) {
    val shape = RoundedCornerShape(20.dp)
    Text(
        text = "MODE: $label",
        color = TextMain,
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier
            .clip(shape)
            .background(Panel)
            .border(2.dp, PanelBorder, shape)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
}