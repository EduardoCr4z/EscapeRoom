package com.cunori.juegodeescape.puzzles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.state.CasaEscapeState
import kotlinx.coroutines.delay

@Composable
fun MemoryPuzzle(game: CasaEscapeState) {
    val sequence = listOf("Azul", "Rojo", "Verde", "Azul")
    val colors = mapOf(
        "Azul" to Color(0xFF2F80ED),
        "Rojo" to Color(0xFFE63946),
        "Verde" to Color(0xFF2A9D8F),
        "Amarillo" to Color(0xFFE9C46A)
    )
    var input by remember { mutableStateOf(listOf<String>()) }
    var flashingIndex by remember { mutableIntStateOf(-1) }
    var message by remember { mutableStateOf("Pulsa reproducir y memoriza la secuencia.") }

    LaunchedEffect(flashingIndex) {
        if (flashingIndex >= 0) {
            delay(650)
            flashingIndex = if (flashingIndex == sequence.lastIndex) -1 else flashingIndex + 1
        }
    }

    SectionCard(title = "Cajas luminosas") {
        Button(onClick = {
            input = emptyList()
            message = "Observa..."
            flashingIndex = 0
        }) {
            Text("Reproducir secuencia")
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
            colors.keys.forEach { name ->
                val isLit = flashingIndex >= 0 && sequence[flashingIndex] == name
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(72.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isLit) colors.getValue(name) else colors.getValue(name).copy(alpha = 0.28f))
                        .border(1.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(8.dp))
                        .clickable(enabled = flashingIndex == -1) {
                            val next = input + name
                            input = next
                            if (sequence.take(next.size) != next) {
                                game.failAttempt()
                                input = emptyList()
                                message = "Secuencia incorrecta. Intenta otra vez."
                            } else if (next.size == sequence.size) {
                                message = "Correcto. La puerta de la sala se abre."
                                game.solveRoom()
                            } else {
                                message = "Bien, continua."
                            }
                        }
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(name.take(1), color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(message)
    }
}
