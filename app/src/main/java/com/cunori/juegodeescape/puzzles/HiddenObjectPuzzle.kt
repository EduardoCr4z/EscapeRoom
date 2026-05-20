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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.state.CasaEscapeState
import kotlinx.coroutines.delay

@Composable
fun HiddenObjectPuzzle(game: CasaEscapeState) {
    val objects = listOf("Cuchara", "Libro", "Linterna", "Llaves", "Cinta")
    var visible by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("Memoriza donde aparece cada objeto.") }

    LaunchedEffect(visible) {
        if (visible) {
            delay(3500)
            visible = false
            message = "Ahora elige la caja donde estaba la linterna."
        }
    }

    SectionCard(title = "Cajas de la cocina") {
        Button(onClick = {
            visible = true
            message = "Observa las cajas..."
        }) {
            Text("Motrar objetos")
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            objects.forEachIndexed { index, item ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(82.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF6B4F36))
                        .border(1.dp, Color(0xFFE8D6B5), RoundedCornerShape(8.dp))
                        .clickable(enabled = !visible) {
                            if (item == "Linterna") {
                                game.solveRoom()
                            } else {
                                game.failAttempt()
                                message = "Esa caja tenia otro objeto. Vuelve a mirar."
                            }
                        }
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (visible) item else "Caja ${index + 1}",
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp
                    )
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(message)
    }
}
