package com.example.playermaker.data.network

import com.example.playermaker.creator.Storage
import com.example.playermaker.data.dto.TracksSearchRequest
import com.example.playermaker.data.dto.TracksSearchResponse
import com.example.playermaker.domain.NetworkClient

class RetrofitNetworkClient(private val storage: Storage) : NetworkClient {

    override fun doRequest(request: Any): TracksSearchResponse {
        val searchList = storage.search((request as TracksSearchRequest).expression)
        return TracksSearchResponse(searchList).apply { resultCode = 200 }
    }
}