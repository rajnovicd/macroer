package com.rajnovicd.macroer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.rajnovicd.macroer.ui.theme.MacroerTheme
import com.rajnovicd.macroer.screens.ThemeMode
import androidx.compose.foundation.isSystemInDarkTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var selectedTheme by remember {
                mutableStateOf(ThemeMode.SYSTEM)
            }

            val systemDarkTheme = isSystemInDarkTheme()

            val darkTheme = when (selectedTheme) {
                ThemeMode.SYSTEM -> systemDarkTheme
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            MacroerTheme(darkTheme = darkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    MacroerNavigation(
                        selectedTheme = selectedTheme,
                        onThemeChange = { selectedTheme = it }
                    )
                }
            }
        }
    }
}
