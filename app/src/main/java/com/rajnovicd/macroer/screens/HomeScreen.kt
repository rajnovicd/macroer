package com.rajnovicd.macroer.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.rajnovicd.macroer.R
import com.rajnovicd.macroer.components.MacroerTopAppBar

@Composable
fun HomeScreen(
    onSettingsClick: () -> Unit
){
    Scaffold(
        topBar = {
            MacroerTopAppBar(
                title = stringResource(R.string.app_name),
                showLogo = true,
                showSettingsButton = true,
                onSettingsClick = onSettingsClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {

        }
    }
}

