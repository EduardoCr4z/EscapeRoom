package com.cunori.juegodeescape.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cunori.juegodeescape.components.RecordsList
import com.cunori.juegodeescape.components.ScreenColumn
import com.cunori.juegodeescape.components.SectionCard
import com.cunori.juegodeescape.state.CasaEscapeState

@Composable
fun HomeScreen(game: CasaEscapeState) {
    ScreenColumn {
        Text(
            text = "Casa Escape",
            color = Color.White,
            fontSize = 40.sp,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Resuelve grandes y curiosos acertijos",
            color = Color(0xFFEFE6D8),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = game::startNewGame, modifier = Modifier.fillMaxWidth()) {
            Text("Iniciar")
        }
        OutlinedButton(
            onClick = game::continueGame,
            enabled = game.elapsedSeconds > 0 || game.unlockedRooms > 1,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continuar")
        }

        SectionCard(title = "Seleccionar nivel"){
            game.rooms.forEachIndexed { index, room ->
                val unlocked = index < game.unlockedRooms
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(enabled = unlocked) { game.selectRoom(index)}
                        .padding(vertical = 10.dp, horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text("${index + 1}. ${room.name}", fontWeight = FontWeight.SemiBold)
                    Text(if(unlocked) "Disponible" else "Bloqueada")
                }
            }
        }

        RecordsList(game.records)
    }
}
