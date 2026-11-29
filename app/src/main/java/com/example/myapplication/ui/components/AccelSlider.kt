package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.unit.IntOffset
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.Green
import com.example.myapplication.ui.theme.TextMain
import kotlin.math.roundToInt

@Composable
fun AccelSlider(
    value: Int,
    onChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val thumbDp = 60.dp
    val thumbPx = with(density) { thumbDp.toPx() }
    var heightPx by remember { mutableIntStateOf(0) }
    val currentOnChange by rememberUpdatedState(onChange)
    val shape = RoundedCornerShape(24.dp)

    val travel = (heightPx - thumbPx).coerceAtLeast(0f)
    val thumbY = ((1f - value / 100f) * travel).roundToInt()
    val fillPx = (heightPx - (thumbY + thumbPx / 2f)).coerceAtLeast(0f)

    Box(
        modifier = modifier
            .width(thumbDp + 20.dp)
            .clip(shape)
            .background(Green.copy(alpha = 0.12f))
            .border(2.dp, Green, shape)
            .onSizeChanged { heightPx = it.height }
            .pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown()
                    fun update(y: Float) {
                        val h = size.height.toFloat()
                        val range = (h - thumbPx).coerceAtLeast(1f)
                        val frac = 1f - ((y - thumbPx / 2f) / range).coerceIn(0f, 1f)
                        currentOnChange((frac * 100f).roundToInt())
                    }
                    update(down.position.y)
                    drag(down.id) { change ->
                        update(change.position.y)
                        change.consume()
                    }
                }
            },
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .width(8.dp)
                .height(with(density) { fillPx.toDp() })
                .clip(RoundedCornerShape(4.dp))
                .background(Green.copy(alpha = 0.7f))
        )
        Box(
            Modifier
                .offset { IntOffset(0, thumbY) }
                .size(thumbDp)
                .clip(CircleShape)
                .background(Green.copy(alpha = 0.35f))
                .border(3.dp, Green, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("⚡", fontSize = 24.sp)
        }
    }
}

@Composable
fun AccelLabels(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text("MAX", color = Green, fontSize = 13.sp, fontWeight = FontWeight.Bold)
        Text("▲", color = Green, fontSize = 18.sp)
        Box(Modifier.size(24.dp, 70.dp), contentAlignment = Alignment.Center) {
            Text(
                text = "ACCEL",
                color = Green,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                softWrap = false,
                modifier = Modifier
                    .wrapContentSize(unbounded = true)
                    .rotate(-90f)
            )
        }
        Text("▼", color = Green, fontSize = 18.sp)
        Text("MIN", color = Green, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    }
}
