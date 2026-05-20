package com.cunori.juegodeescape.puzzles

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.state.CasaEscapeState

@Composable
fun CodePuzzle(game: CasaEscapeState) {
    var code by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Ingresa el codigo de tres cifras.") }

    SectionCard(title = "Hoja de pistas") {
        Text("1. El numero 5 no esta en el codigo.")
        Text("2. El numero 3 no esta en el codigo.")
        Text("3. El numero 2 esta en el codigo y lugar correcto.")
        Text("4. El numero 0 esta en el codigo pero no en el lugar correcto.")
        Text("5. El numero 6 esta en el codigo y en el lugar correcto.")
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = code,
            onValueChange = { if (it.length <= 3) code = it.filter(Char::isDigit) },
            label = { Text("Codigo") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = {
                if (code == "260") {
                    game.solveRoom()
                } else {
                    game.failAttempt()
                    message = "El candado no cede. Revisa las posiciones."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Probar codigo")
        }
        Text(message, modifier = Modifier.padding(top = 8.dp))
    }
}
