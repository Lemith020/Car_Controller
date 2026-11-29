package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.Amber
import com.example.myapplication.ui.theme.Cyan
import com.example.myapplication.ui.theme.Panel
import com.example.myapplication.ui.theme.PanelBorder
import com.example.myapplication.ui.theme.TextDim

@Composable
fun ToggleButtons(
    headlight: Boolean,
    horn: Boolean,
    onHeadlight: () -> Unit,
    onHorn: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        PillButton("💡", "HEADLIGHT", headlight, Cyan, Modifier.clickable(onClick = onHeadlight))
        PillButton("📢", "HORN", horn, Amber, Modifier.holdable({ onHorn(true) }, { onHorn(false) }))
    }
}

@Composable
private fun PillButton(
    icon: String,
    label: String,
    on: Boolean,
    accent: Color,
    gesture: Modifier
) {
    val shape = RoundedCornerShape(12.dp)
    Row(
        modifier = Modifier
            .height(44.dp)
            .clip(shape)
            .background(if (on) accent.copy(alpha = 0.25f) else Panel)
            .border(2.dp, if (on) accent else PanelBorder, shape)
            .then(gesture)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(icon, fontSize = 16.sp)
        Text(
            text = label,
            color = if (on) accent else TextDim,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            softWrap = false
        )
    }
}
