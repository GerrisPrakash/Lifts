package com.example.lifts.ui.screens.logs

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LogsScreen() {
    Scaffold { innerPadding ->
        Text(
            text = "logs Screen",
            modifier = androidx.compose.ui.Modifier.padding(innerPadding)
        )
    }
}