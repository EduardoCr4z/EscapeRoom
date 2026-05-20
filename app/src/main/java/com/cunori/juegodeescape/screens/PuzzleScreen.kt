package com.cunori.juegodeescape.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cunori.juegodeescape.components.ScreenColumn
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.components.TopStatus
import com.cunori.juegodeescape.model.Screen
import com.cunori.juegodeescape.puzzles.AssociationPuzzle
import com.cunori.juegodeescape.puzzles.CodePuzzle
import com.cunori.juegodeescape.puzzles.HiddenObjectPuzzle
import com.cunori.juegodeescape.puzzles.KeyPuzzle
import com.cunori.juegodeescape.puzzles.MemoryPuzzle
import com.cunori.juegodeescape.state.CasaEscapeState

@Composable
fun PuzzleScreen(game: CasaEscapeState) {
    var hint by remember(game.currentRoomIndex) { mutableStateOf("") }

    ScreenColumn {
        TopStatus(game)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = game.currentRoom.puzzleName,
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = { game.screen = Screen.Room }) {
                Text("Volver")
            }
        }

        SectionCard(title = "Reto") {
            Text(game.currentRoom.description)
            Spacer(Modifier.height(10.dp))
            OutlinedButton(onClick = { hint = game.useHint() }) {
                Text("Usar pista (${game.hintsLeft})")
            }
            AnimatedVisibility(visible = hint.isNotBlank()) {
                Text(
                    text = hint,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

        when (game.currentRoomIndex) {
            0 -> MemoryPuzzle(game)
            1 -> HiddenObjectPuzzle(game)
            2 -> CodePuzzle(game)
            3 -> AssociationPuzzle(game)
            else -> KeyPuzzle(game)
        }
    }
}
