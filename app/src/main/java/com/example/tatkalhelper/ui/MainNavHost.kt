package com.example.tatkalhelper.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tatkalhelper.ui.screens.MainScreen
import com.example.tatkalhelper.ui.screens.PassengerListScreen
import com.example.tatkalhelper.ui.screens.ReminderListScreen

@Composable
fun MainNavHost(modifier: Modifier = Modifier) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "home") {
        composable("home") { MainScreen(nav) }
        composable("passengers") { PassengerListScreen(nav) }
        composable("reminders") { ReminderListScreen(nav) }
    }
}
