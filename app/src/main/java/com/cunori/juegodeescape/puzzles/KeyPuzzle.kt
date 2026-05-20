package com.cunori.juegodeescape.puzzles

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.state.CasaEscapeState

@Composable
fun KeyPuzzle(game: CasaEscapeState) {
    var message by remember { mutableStateOf("Observa la cerradura: dorada, circular y pulida.") }
    val keys = listOf("Oxidada", "Dorada", "Forma rara")

    SectionCard(title = "Puerta final") {
        Text("Cerraduras disponibles:")
        Text("- Puerta vieja: cerradura oxidada y rectangular.")
        Text("- Puerta final: cerradura dorada y circular.")
        Text("- Baul: cerradura irregular con forma triangular.")
        Spacer(Modifier.height(12.dp))
        keys.forEach { key ->
            OutlinedButton(
                onClick = {
                    if (key == "Dorada") {
                        game.solveRoom()
                    } else {
                        game.failAttempt()
                        message = "La llave $key no encaja en la salida."
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Probar llave $key")
            }
        }
        Text(message, modifier = Modifier.padding(top = 8.dp))
    }
}
