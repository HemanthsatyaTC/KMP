package com.example.myapplication.network

import com.example.myapplication.models.TendersResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class TendersApi (
    private val client: HttpClient,
) {
    suspend fun getPolandTenders(): TendersResponse {
        return client
            .get("https://tenders.guru/api/pl/tenders")
            .body()
    }
}