package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.DriveMode
import com.example.myapplication.ui.theme.Purple
import com.example.myapplication.ui.theme.TextDim
import com.example.myapplication.ui.theme.TextMain

fun Modifier.holdable(onPress: () -> Unit, onRelease: () -> Unit): Modifier = composed {
    val press by rememberUpdatedState(onPress)
    val release by rememberUpdatedState(onRelease)
    pointerInput(Unit) {
        detectTapGestures(
            onPress = {
                press()
                tryAwaitRelease()
                release()
            }
        )
    }
}

@Composable
fun DirectionPad(
    active: DriveMode,
    onPress: (DriveMode) -> Unit,
    onRelease: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        DirButton("▲", "FORWARD", DriveMode.FORWARD, active, TextDim, onPress, onRelease)
        Row(verticalAlignment = Alignment.CenterVertically) {
            DirButton("↺", "SPIN L", DriveMode.SPIN_LEFT, active, Purple, onPress, onRelease)
            Spacer(Modifier.width(92.dp))
            DirButton("↻", "SPIN R", DriveMode.SPIN_RIGHT, active, Purple, onPress, onRelease)
        }
        DirButton("▼", "REVERSE", DriveMode.REVERSE, active, TextDim, onPress, onRelease)
    }
}

@Composable
private fun DirButton(
    icon: String,
    label: String,
    mode: DriveMode,
    active: DriveMode,
    accent: Color,
    onPress: (DriveMode) -> Unit,
    onRelease: () -> Unit
) {
    val on = active == mode
    val shape = RoundedCornerShape(14.dp)
    Column(
        modifier = Modifier
            .requiredSize(90.dp, 64.dp)
            .clip(shape)
            .background(accent.copy(alpha = if (on) 0.4f else 0.12f))
            .border(2.dp, if (on) accent else accent.copy(alpha = 0.6f), shape)
            .holdable({ onPress(mode) }, onRelease),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(icon, color = accent, fontSize = 20.sp)
        Text(
            text = label,
            color = TextMain,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            softWrap = false
        )
    }
}
