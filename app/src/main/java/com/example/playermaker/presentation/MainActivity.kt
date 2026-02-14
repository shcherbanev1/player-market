package com.example.playermaker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.playermaker.presentation.navigation.PlaylistHost
import com.example.playermaker.presentation.ui.theme.PlayerMakerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val context = this
        setContent {
            PlayerMakerTheme {
                PlaylistHost()
            }
        }
    }
}