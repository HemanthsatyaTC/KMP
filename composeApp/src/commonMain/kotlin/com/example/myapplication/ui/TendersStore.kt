package com.example.myapplication.ui

import com.example.myapplication.repository.TendersRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TendersStore (
    private val scope: CoroutineScope,
    private val repository: TendersRepository,
) {
    private val _state = MutableStateFlow(TendersUiState())
    val state: StateFlow<TendersUiState> = _state

    fun load() {
        _state.update { it.copy(isLoading = true, error = null) }

        scope.launch {
            try {
                val tenders = repository.fetchTenders()
                _state.update { it.copy(isLoading = false, items = tenders) }
            } catch (t: Throwable) {
                _state.update { it.copy(isLoading = false, error = (t.message ?: "Something went wrong")) }
            }
        }
    }
}