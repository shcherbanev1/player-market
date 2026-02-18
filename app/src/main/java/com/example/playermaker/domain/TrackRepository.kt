package com.example.playermaker.domain

import com.example.playermaker.data.network.Track

interface TrackRepository {
    suspend fun searchTracks(expression: String): List<Track>
}
