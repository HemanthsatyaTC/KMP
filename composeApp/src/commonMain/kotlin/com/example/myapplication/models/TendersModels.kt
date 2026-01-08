package com.example.myapplication.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TendersResponse(
    @SerialName("page_count") val pageCount: Int? = null,
    @SerialName("page_number") val pageNumber: Int? = null,
    @SerialName("page_size") val pageSize: Int? = null,
    val total: Int? = null,
    val data: List<TenderDto> = emptyList(),
)

@Serializable
data class TenderDto(
    val id: String? = null,
    val title: String? = null,
    val date: String? = null,
    @SerialName("deadline_date") val deadlineDate: String? = null,
)
