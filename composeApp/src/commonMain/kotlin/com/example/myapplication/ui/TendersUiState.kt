package com.example.myapplication.ui

import com.example.myapplication.models.TenderDto

data class TendersUiState(
    val isLoading: Boolean = false,
    val items: List<TenderDto> = emptyList(),
    val error: String? = null,

    )
