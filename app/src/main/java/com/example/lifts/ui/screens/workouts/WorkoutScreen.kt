package com.example.lifts.ui.screens.workouts

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun WorkoutScreen() {
    Scaffold { innerPadding ->
        Text(
            text = "workout Screen",
            modifier = androidx.compose.ui.Modifier.padding(innerPadding)
        )
    }
}