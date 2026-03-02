package com.example.playlistmaker.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.playlistmaker.presentation.screens.favourite.FavouriteScreen
import com.example.playlistmaker.presentation.screens.main.MainScreen
import com.example.playlistmaker.presentation.screens.playlist.PlaylistScreen
import com.example.playlistmaker.presentation.screens.search.SearchScreen
import com.example.playlistmaker.presentation.screens.settings.SettingsScreen


@Composable
fun PlaylistHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.route
    ) {
        composable(Screen.MAIN.route) {
            MainScreen(
                onNavigateToSearch = {
                    navController.navigate(Screen.SEARCH.route)
                },
                onNavigateToPlaylist = {
                    navController.navigate(Screen.PLAYLIST.route)
                },
                onNavigateToFavourite = {
                    navController.navigate(Screen.FAVOURITE.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.SETTINGS.route)
                }
            )
        }
        composable(Screen.SEARCH.route) {
            SearchScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.SETTINGS.route) {
            SettingsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.FAVOURITE.route) {
            FavouriteScreen()
        }
        composable(Screen.PLAYLIST.route) {
            PlaylistScreen()
        }
    }
}



enum class Screen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    FAVOURITE("favourite"),
    SETTINGS("settings"),
    PLAYLIST("playlist")
}