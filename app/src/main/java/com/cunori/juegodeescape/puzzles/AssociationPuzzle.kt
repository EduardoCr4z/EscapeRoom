package com.cunori.juegodeescape.puzzles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.state.CasaEscapeState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AssociationPuzzle(game: CasaEscapeState) {
    val correct = mapOf(
        "Cepillo" to "Baño",
        "Sarten" to "Cocina",
        "Control" to "Sala",
        "Martillo" to "Taller"
    )
    val rooms = listOf("Baño", "Cocina", "Sala", "Taller")
    val assignments = remember { mutableStateMapOf<String, String>() }
    var selectedObject by remember { mutableStateOf<String?>(null) }
    var message by remember { mutableStateOf("Slecciona un objeto y luego su habitacion.") }
    SectionCard(title = "Asociacion de objetos") {
        Text("Objetos")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            correct.keys.forEach { item ->
                ElevatedButton(onClick = { selectedObject = item }) {
                    Text(if (assignments.containsKey(item)) "$item -> ${assignments[item]}" else item)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Habitaciones")
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            rooms.forEach { room ->
                OutlinedButton(
                    onClick = {
                        val item = selectedObject
                        if (item == null) {
                            message = "Primero selecciona un objeto."
                        } else {
                            assignments[item] = room
                            selectedObject = null
                            message = "$item enviado a $room."
                        }
                    }
                ) {
                    Text(room)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = {
                if (assignments.size == correct.size && correct.all { assignments[it.key] == it.value }) {
                    game.solveRoom()
                } else {
                    game.failAttempt()
                    message = "Hay asociaciones incorrectas o incompletas."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Validar asociaciones")
        }
        Text(message, modifier = Modifier.padding(top = 8.dp))
    }
}
