package com.rajnovicd.macroer

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.rajnovicd.macroer.components.MacroerBottomBar
import com.rajnovicd.macroer.screens.HomeScreen
import com.rajnovicd.macroer.screens.SettingsScreen
import com.rajnovicd.macroer.screens.ThemeMode

enum class Destination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(
        route = "home",
        label = "Home",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    MACROS(
        route = "macros",
        label = "My Macros",
        selectedIcon = Icons.Filled.Layers,
        unselectedIcon = Icons.Outlined.Layers
    ),
    EDITOR(
        route = "editor",
        label = "Editor",
        selectedIcon = Icons.Filled.Edit,
        unselectedIcon = Icons.Outlined.Edit
    )
}

@Composable
fun MacroerNavigation(
    selectedTheme: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit
) {
    val navController = rememberNavController()

    val navBackStackEntry =
        navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry.value?.destination?.route

    val showBottomBar = Destination.entries.any {
        it.route == currentRoute
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                MacroerBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { destination ->
                        navController.navigate(destination.route) {
                            popUpTo(Destination.HOME.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Destination.HOME.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Destination.HOME.route) {
                HomeScreen(
                    onSettingsClick = {
                        navController.navigate("settings")
                    }
                )
            }

            composable(Destination.MACROS.route) {
                // MyMacrosScreen()
            }

            composable(Destination.EDITOR.route) {
                // MacroEditorScreen()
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
}