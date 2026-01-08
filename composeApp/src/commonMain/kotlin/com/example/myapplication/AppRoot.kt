package com.example.myapplication

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.example.myapplication.di.AppContainer

@Composable
fun AppRoot() {
    val container = remember { AppContainer() }
    App(container)
}