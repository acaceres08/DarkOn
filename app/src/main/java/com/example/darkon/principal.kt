package com.example.darkon

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Principal(navController: NavController) {
    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text("DarkOn") },
                actions = { Icon(Icons.Default.Menu, null) }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Inicio") },
                    selected = true,
                    onClick = {}
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text("Ajustes") },
                    selected = false,
                    onClick = { navController.navigate("settings") }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = {},
                modifier = Modifier.size(180.dp),
                shape = MaterialTheme.shapes.large
            ) {
                Text("Pulsar")
            }
        }
    }
}

@Composable
fun SmallTopAppBar(title: @Composable () -> Unit, actions: @Composable () -> Unit) {
    TODO("Not yet implemented")
}
