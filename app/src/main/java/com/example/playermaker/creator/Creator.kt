package com.example.playermaker.creator

import com.example.playermaker.data.network.RetrofitNetworkClient
import com.example.playermaker.data.network.TrackRepositoryImpl
import com.example.playermaker.domain.TrackRepository

object Creator {
    fun getTracksRepository(): TrackRepository {
        return TrackRepositoryImpl(RetrofitNetworkClient(Storage()))
    }
}