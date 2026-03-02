package com.example.playlistmaker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.playlistmaker.presentation.navigation.PlaylistHost
import com.example.playlistmaker.presentation.ui.theme.PlayerMakerTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlayerMakerTheme {
                PlaylistHost()
            }
        }
    }
}