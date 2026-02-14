package com.example.playermaker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.playermaker.presentation.navigation.PlaylistHost
import com.example.playermaker.presentation.screens.search.SearchViewModel
import com.example.playermaker.presentation.ui.theme.PlayerMakerTheme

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