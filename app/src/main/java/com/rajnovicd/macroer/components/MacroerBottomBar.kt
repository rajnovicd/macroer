package com.rajnovicd.macroer.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.rajnovicd.macroer.Destination

@Composable
fun MacroerBottomBar(
    currentRoute: String?,
    onNavigate: (Destination) -> Unit
) {
    NavigationBar(
        windowInsets = NavigationBarDefaults.windowInsets
    ) {
        Destination.entries.forEach { destination ->

            val selected = currentRoute == destination.route

            NavigationBarItem(
                selected = selected,
                onClick = {
                    onNavigate(destination)
                },
                icon = {
                    Icon(
                        imageVector = if (selected) {
                            destination.selectedIcon
                        } else {
                            destination.unselectedIcon
                        },
                        contentDescription = destination.label
                    )
                },
                label = {
                    Text(destination.label)
                }
            )
        }
    }
}