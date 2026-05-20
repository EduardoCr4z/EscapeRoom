package com.cunori.juegodeescape.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cunori.juegodeescape.components.RoomIllustration
import com.cunori.juegodeescape.components.ScreenColumn
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.components.TopStatus
import com.cunori.juegodeescape.model.Screen
import com.cunori.juegodeescape.state.CasaEscapeState

@Composable
fun RoomScreen(game: CasaEscapeState) {
    ScreenColumn {
        TopStatus(game)
        Text(
            text = game.currentRoom.name,
            color = Color.White,
            fontSize = 34.sp,
            fontWeight = FontWeight.Black
        )

        RoomIllustration(game.currentRoomIndex)

        SectionCard(title = game.currentRoom.puzzleName) {
            Text(game.currentRoom.place)
            Spacer(Modifier.height(8.dp))
            Text(game.currentRoom.description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Button(onClick = game::openPuzzle, modifier = Modifier.fillMaxWidth()) {
            Text("Resolver acertijo")
        }
        OutlinedButton(onClick = { game.screen = Screen.Home }, modifier = Modifier.fillMaxWidth()) {
            Text("Regresar al inicio")
        }
    }
}
