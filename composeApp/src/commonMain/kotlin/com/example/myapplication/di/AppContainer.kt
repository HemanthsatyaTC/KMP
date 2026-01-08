package com.example.myapplication.di

import com.example.myapplication.network.HttpClientFactory
import com.example.myapplication.network.TendersApi
import com.example.myapplication.repository.TendersRepository

class AppContainer {
    private val client = HttpClientFactory.create()

    private val tendersApi = TendersApi(client)

    val tendersRepository: TendersRepository = TendersRepository(tendersApi)
}