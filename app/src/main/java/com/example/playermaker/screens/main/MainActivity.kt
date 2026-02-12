package com.example.playermaker.screens.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playermaker.R
import com.example.playermaker.screens.favourite.FavouriteActivity
import com.example.playermaker.screens.playlists.PlaylistsActivity
import com.example.playermaker.screens.search.SearchActivity
import com.example.playermaker.screens.settings.SettingsActivity
import com.example.playermaker.ui.theme.PlayerMakerTheme
import kotlin.jvm.java

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val context = this
        setContent {
            PlayerMakerTheme {
                Scaffold(
                    modifier = Modifier.Companion.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.primary
                ) { innerPadding ->
                    Column(
                        modifier = Modifier.Companion
                            .fillMaxSize()
                    ) {
                        Spacer(
                            modifier = Modifier.Companion.height(
                                WindowInsets.Companion.statusBars.asPaddingValues()
                                    .calculateTopPadding()
                            )
                        )
                        Text(
                            modifier = Modifier.Companion.padding(23.dp),
                            text = stringResource(R.string.playlist_maker_title),
                            fontSize = 22.sp,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Companion.SemiBold
                        )
                        Spacer(modifier = Modifier.Companion.height(16.dp))

                        Surface(
                            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.Companion
                                .fillMaxSize()
                        ) {
                            Column(
                                modifier = Modifier.Companion
                                    .fillMaxSize()
                                    .padding(8.dp)
                            ) {
                                NavigationButton(
                                    onClick = {
                                        val intent = Intent(context, SearchActivity::class.java)
                                        startActivity(intent)
                                    },
                                    icon = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_search),
                                            contentDescription = stringResource(R.string.search_icon)
                                        )
                                    },
                                    buttonText = stringResource(R.string.search_button)
                                )

                                NavigationButton(
                                    onClick = {
                                        val intent = Intent(context, PlaylistsActivity::class.java)
                                        startActivity(intent)
                                    },
                                    icon = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_playlist),
                                            contentDescription = stringResource(R.string.playlist_icon)
                                        )
                                    },
                                    buttonText = stringResource(R.string.playlist_button)
                                )
                                NavigationButton(
                                    onClick = {
                                        val intent = Intent(context, FavouriteActivity::class.java)
                                        startActivity(intent)
                                    },
                                    icon = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_favourite),
                                            contentDescription = stringResource(R.string.favourite_icon)
                                        )
                                    },
                                    buttonText = stringResource(R.string.favourite_button)
                                )
                                NavigationButton(
                                    onClick = {
                                        val intent = Intent(context, SettingsActivity::class.java)
                                        startActivity(intent)
                                    },
                                    icon = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_settings),
                                            contentDescription = stringResource(R.string.settings_icon)
                                        )
                                    },
                                    buttonText = stringResource(R.string.settings_button)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}