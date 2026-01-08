package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.di.AppContainer
import com.example.myapplication.ui.TendersStore


@Composable
fun App(container: AppContainer) {
    MaterialTheme {
        val scope = rememberCoroutineScope()

        val store = remember {
            TendersStore(scope, container.tendersRepository)
        }

        val state by store.state.collectAsState()
        LaunchedEffect(Unit) { store.load() }

        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("Poland Tenders", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))

            when {
                state.isLoading -> CircularProgressIndicator()
                state.error != null -> {
                    Text("Error: ${state.error}")
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { store.load() }) { Text("Retry") }
                }
                else -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(state.items) { item ->
                            Card(Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(12.dp)) {
                                    Text(item.title ?: "(No title)", style = MaterialTheme.typography.titleMedium)
                                    if (!item.date.isNullOrBlank()) Text(item.date!!)
                                    if (!item.deadlineDate.isNullOrBlank()) Text("Deadline: ${item.deadlineDate}")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}