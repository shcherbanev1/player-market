package com.example.playermaker.domain

import com.example.playermaker.data.network.Track

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
}