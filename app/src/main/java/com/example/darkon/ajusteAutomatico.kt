package com.example.darkon

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AjustesAutomatico(navController: NavController) {
    var luz by remember { mutableStateOf(true) }
    var porcentaje by remember { mutableFloatStateOf(50f) }
    var formato by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text("Ajustes del modo Automático") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Utilizar modo sensible a la luz")
                Switch(checked = luz, onCheckedChange = { luz = it })
            }

            if (luz) {
                Text("Porcentaje de luz: ${porcentaje.toInt()}%")
                Slider(value = porcentaje, onValueChange = { porcentaje = it }, valueRange = 0f..100f)
            }

            Spacer(Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Utilizar ajuste por horario fijo")
                Switch(checked = formato, onCheckedChange = { formato = it })
            }

            if (formato) {
                Text("Formato horario")
                Row {
                    AssistChip(onClick = {}, label = { Text("12 hrs") })
                    Spacer(Modifier.width(8.dp))
                    AssistChip(onClick = {}, label = { Text("24 hrs") })
                }

                Spacer(Modifier.height(16.dp))
                Text("Hora de abrir persianas: 08:00 hrs")
                Text("Hora de cerrar persianas: 20:30 hrs")
            }
        }
    }
}
