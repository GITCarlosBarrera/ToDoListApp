package com.example.todolistapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Task(
    val title: String,
    val description: String
) {
    var isDone by mutableStateOf(false)
        private set

    fun toggleDone() {
        isDone = !isDone
    }
}
