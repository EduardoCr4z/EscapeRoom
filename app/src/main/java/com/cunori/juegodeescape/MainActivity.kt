package com.cunori.juegodeescape

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.cunori.juegodeescape.ui.theme.JuegoDeEscapeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JuegoDeEscapeTheme(dynamicColor = false) {
                CasaEscapeApp()
            }
        }
    }
}
