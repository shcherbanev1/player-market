package com.example.playermaker.domain

import com.example.playermaker.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}