package com.rajnovicd.macroer

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rajnovicd.macroer.screens.HomeScreen
import com.rajnovicd.macroer.screens.SettingsScreen
import com.rajnovicd.macroer.screens.ThemeMode

@Composable
fun MacroerNavigation(
    selectedTheme: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                onSettingsClick = {
                    navController.navigate("settings")
                }
            )
        }

        composable("settings") {
            SettingsScreen(
                selectedTheme = selectedTheme,
                onThemeChange = onThemeChange,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}