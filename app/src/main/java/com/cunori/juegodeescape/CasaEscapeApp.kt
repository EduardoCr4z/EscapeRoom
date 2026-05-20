package com.cunori.juegodeescape

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.cunori.juegodeescape.model.Screen
import com.cunori.juegodeescape.screens.HomeScreen
import com.cunori.juegodeescape.screens.PuzzleScreen
import com.cunori.juegodeescape.screens.RoomScreen
import com.cunori.juegodeescape.state.CasaEscapeState
import kotlinx.coroutines.delay

@Composable
fun CasaEscapeApp() {
    val game = remember { CasaEscapeState() }

    LaunchedEffect(game.isRunning) {
        while (game.isRunning) {
            delay(1000)
            game.elapsedSeconds++
        }
    }

    BackHandler(enabled = game.screen != Screen.Home) {
        game.goBack()
    }

    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF12100E), Color(0xFF2D2A22), Color(0xFF102A2D))
                    )
                )
                .padding(innerPadding)
        ) {
            when (game.screen) {
                Screen.Home -> HomeScreen(game)
                Screen.Room -> RoomScreen(game)
                Screen.Puzzle -> PuzzleScreen(game)
                else -> {}
            }
        }
    }
}
