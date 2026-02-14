package com.example.playermaker.creator

import com.example.playermaker.data.network.RetrofitNetworkClient
import com.example.playermaker.data.network.TracksRepositoryImpl
import com.example.playermaker.domain.TracksRepository

object Creator {
    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient(Storage()))
    }
}