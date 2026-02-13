package com.example.playermaker.screens.main

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import com.example.playermaker.R


@Composable
fun MainScreen(
    onNavigateToSearch: () -> Unit,
    onNavigateToPlaylist: () -> Unit,
    onNavigateToFavourite: () -> Unit,
    onNavigateToSettings: () -> Unit,
) {
    MainContent(
        onNavigateToSearch = onNavigateToSearch,
        onNavigateToPlaylist = onNavigateToPlaylist,
        onNavigateToFavourite = onNavigateToFavourite,
        onNavigateToSettings = onNavigateToSettings
    )
}


@Composable
fun MainContent(
    modifier: Modifier = Modifier,
    onNavigateToSearch: () -> Unit,
    onNavigateToPlaylist: () -> Unit,
    onNavigateToFavourite: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Scaffold(
        modifier = Modifier.Companion.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.primary
    ) { innerPadding ->
        Column(
            modifier = modifier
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
                        onClick = onNavigateToSearch,
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_search),
                                contentDescription = stringResource(R.string.search_icon)
                            )
                        },
                        buttonText = stringResource(R.string.search_button)
                    )

                    NavigationButton(
                        onClick = onNavigateToPlaylist,
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_playlist),
                                contentDescription = stringResource(R.string.playlist_icon)
                            )
                        },
                        buttonText = stringResource(R.string.playlist_button)
                    )
                    NavigationButton(
                        onClick = onNavigateToFavourite,
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_favourite),
                                contentDescription = stringResource(R.string.favourite_icon)
                            )
                        },
                        buttonText = stringResource(R.string.favourite_button)
                    )
                    NavigationButton(
                        onClick = onNavigateToSettings,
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