package com.example.lifts.ui.screens.lifts

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LiftScreen() {
    Scaffold { innerPadding ->
        Text(
            text = "Lift Screen",
            modifier = androidx.compose.ui.Modifier.padding(innerPadding)
        )
    }
}