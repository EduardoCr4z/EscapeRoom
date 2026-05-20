package com.cunori.juegodeescape.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.cunori.juegodeescape.model.PlayerRecord
import com.cunori.juegodeescape.utils.formatTime

@Composable
fun RecordsList(records: List<PlayerRecord>) {
    SectionCard(title = "Ultimos jugadores") {
        if (records.isEmpty()) {
            Text("Aun no hay records guardados.")
        } else {
            records.forEachIndexed { index, record ->
                Text("${index + 1}. ${record.name} - ${formatTime(record.timeSeconds)} - ${record.attempts} intentos")
            }
        }
    }
}
