package com.cunori.juegodeescape.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RoomIllustration(index: Int) {
    val colors = listOf(
        listOf(Color(0xFF5D4037), Color(0xFFBCAAA4)),
        listOf(Color(0xFF31572C), Color(0xFFFFE8A3)),
        listOf(Color(0xFF3D405B), Color(0xFFE07A5F)),
        listOf(Color(0xFF283618), Color(0xFFBC6C25)),
        listOf(Color(0xFF1B263B), Color(0xFF778DA9))
    )
    val palette = colors[index % colors.size]
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Brush.linearGradient(palette))
            .border(1.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(8.dp))
            .padding(18.dp)
    ) {
        Surface(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .width(88.dp)
                .height(92.dp),
            color = Color.Black.copy(alpha = 0.25f),
            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
        ) {}
        Row(
            modifier = Modifier.align(Alignment.CenterEnd),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            repeat(3) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.White.copy(alpha = 0.22f))
                )
            }
        }
    }
}
