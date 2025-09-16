package com.example.lifts.ui.navigation


import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState

import com.example.lifts.ui.screens.lifts.LiftScreen
import com.example.lifts.ui.screens.logs.LogsScreen
import com.example.lifts.ui.screens.workouts.WorkoutScreen

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("LiftScreen", "LiftScreen")
    object History : Screen("LogsScreen", "LogsScreen")
    object Profile : Screen("WorkoutScreen", "WorkoutScreen")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) { LiftScreen() }
            composable(Screen.History.route) { LogsScreen() }
            composable(Screen.Profile.route) { WorkoutScreen() }
        }
    }
}

@Composable
fun BottomNavBar(navController: NavHostController) {
    val screens = listOf(Screen.Home, Screen.History, Screen.Profile)
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStack?.destination?.route

    NavigationBar {
        screens.forEach { screen ->
            NavigationBarItem(
                selected = currentDestination == screen.route,
                onClick = { navController.navigate(screen.route) },
                label = { Text(screen.title) },
                icon = { Icon(Icons.Default.Favorite, contentDescription = screen.title) } // placeholder icon
            )
        }
    }
}