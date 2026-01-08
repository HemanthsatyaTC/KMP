package com.example.myapplication.repository

import com.example.myapplication.models.TenderDto
import com.example.myapplication.network.TendersApi

class TendersRepository(
    private val api: TendersApi
) {
    suspend fun fetchTenders(): List<TenderDto> {
        return api.getPolandTenders().data
    }
}