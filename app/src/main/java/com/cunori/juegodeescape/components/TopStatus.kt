package com.cunori.juegodeescape.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cunori.juegodeescape.state.CasaEscapeState
import com.cunori.juegodeescape.utils.formatTime

@Composable
fun TopStatus(game: CasaEscapeState) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Tiempo ${formatTime(game.elapsedSeconds)}", color = Color.White, fontWeight = FontWeight.Bold)
            Text("Pistas ${game.hintsLeft}", color = Color.White, fontWeight = FontWeight.Bold)
            Text("Intentos ${game.attempts}", color = Color.White, fontWeight = FontWeight.Bold)
        }
        LinearProgressIndicator(
            progress = { game.unlockedRooms / game.rooms.size.toFloat() },
            modifier = Modifier.fillMaxWidth()
        )

    }
}
