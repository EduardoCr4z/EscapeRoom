package com.cunori.juegodeescape.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.cunori.juegodeescape.model.EscapeRoom
import com.cunori.juegodeescape.model.PlayerRecord
import com.cunori.juegodeescape.model.Screen

class CasaEscapeState {
    val rooms = listOf(
        EscapeRoom(
            name = "Sala",
            place = "Una sala con cuadros torcidos, cuatro cajas luminosas y una puerta cerrada.",
            puzzleName = "Memoria de luces",
            description = "Repite la secuencia Azul, Rojo, Verde, Azul tocando las cajas correctas.",
            hint = "La primera y la ultima luz son del mismo color."
        ),
        EscapeRoom(
            name = "Cocina",
            place = "Cinco cajas descansan sobre una mesa. Algo util quedo escondido entre utensilios.",
            puzzleName = "Objeto oculto",
            description = "Mira los objetos unos segundos y responde en que caja estaba la linterna.",
            hint = "La linterna estaba hacia el centro de la mesa."
        ),
        EscapeRoom(
            name = "Dormitorio",
            place = "Un armario antiguo protege una salida secreta con un candado de tres cifras.",
            puzzleName = "Codigo del armario",
            description = "Deduce el codigo usando las pistas de la hoja cercana.",
            hint = "El codigo termina combinando 2, 6 y 0."
        ),
        EscapeRoom(
            name = "Taller",
            place = "Herramientas y objetos de toda la casa estan mezclados sobre un banco de trabajo.",
            puzzleName = "Objetos y habitaciones",
            description = "Asocia cada objeto con su habitacion correcta.",
            hint = "Piensa donde se usa cada objeto en la vida diaria."
        ),
        EscapeRoom(
            name = "Sotano",
            place = "La salida esta al fondo. Tres llaves cuelgan frente a cerraduras distintas.",
            puzzleName = "La llave correcta",
            description = "Elige la llave que encaja con la cerradura dorada y circular de la puerta final.",
            hint = "La cerradura final coincide en color y forma con una llave elegante."
        )
    )

    var screen by mutableStateOf(Screen.Home)
    var currentRoomIndex by mutableIntStateOf(0)
    var unlockedRooms by mutableIntStateOf(1)
    var hintsLeft by mutableIntStateOf(3)
    var attempts by mutableIntStateOf(0)
    var elapsedSeconds by mutableIntStateOf(0)
    var isRunning by mutableStateOf(false)
    val records = mutableStateListOf<PlayerRecord>()

    val currentRoom: EscapeRoom
        get() = rooms[currentRoomIndex]

    fun startNewGame() {
        screen = Screen.Room
        currentRoomIndex = 0
        unlockedRooms = 1
        hintsLeft = 3
        attempts = 0
        elapsedSeconds = 0
        isRunning = true
    }

    fun continueGame() {
        screen = Screen.Room
        isRunning = true
    }

    fun selectRoom(index: Int) {
        currentRoomIndex = index.coerceIn(0, unlockedRooms - 1)
        screen = Screen.Room
        isRunning = true
    }

    fun openPuzzle() {
        screen = Screen.Puzzle
    }

    fun useHint(): String {
        return if (hintsLeft > 0) {
            hintsLeft--
            currentRoom.hint
        } else {
            "Ya no quedan pistas disponibles."
        }
    }

    fun failAttempt() {
        attempts++
    }

    fun solveRoom() {
        if (currentRoomIndex == rooms.lastIndex) {
            isRunning = false
            screen = Screen.Victory
            return
        }

        currentRoomIndex++
        unlockedRooms = maxOf(unlockedRooms, currentRoomIndex + 1)
        screen = Screen.Room
    }

    fun goBack() {
        screen = when (screen) {
            Screen.Puzzle -> Screen.Room
            Screen.Room -> Screen.Home
            Screen.Victory -> Screen.Home
            Screen.Home -> Screen.Home
        }
    }

    fun saveRecord(playerName: String) {
        val cleanName = playerName.trim().ifBlank { "Jugador" }
        records.add(0, PlayerRecord(cleanName, elapsedSeconds, attempts))
        while (records.size > 5) records.removeAt(records.lastIndex)
    }
}
