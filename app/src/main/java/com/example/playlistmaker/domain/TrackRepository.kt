package com.example.playlistmaker.domain

import com.example.playlistmaker.data.network.Track


interface TrackRepository {
    suspend fun searchTracks(expression: String): List<Track>
}
