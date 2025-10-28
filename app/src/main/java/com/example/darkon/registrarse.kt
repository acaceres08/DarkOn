package com.example.darkon

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Registrarse(navController: NavController) {
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var nacimiento by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }
    var repetirContraseña by remember { mutableStateOf("") }
    var terminos by remember { mutableStateOf(false) }
    var politicas by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text("Formulario de Registro") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(value = nombre, onValueChange = { nombre = it },
                label = { Text("Nombre") }, leadingIcon = { Icon(Icons.Default.Person, null) }, modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = apellido, onValueChange = { apellido = it },
                label = { Text("Apellido") }, leadingIcon = { Icon(Icons.Default.Person, null) }, modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = nacimiento, onValueChange = { nacimiento = it },
                label = { Text("Fecha de nacimiento") }, leadingIcon = { Icon(Icons.Default.DateRange, null) }, modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = correo, onValueChange = { correo = it },
                label = { Text("Correo") }, leadingIcon = { Icon(Icons.Default.Email, null) }, modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = contraseña, onValueChange = { contraseña = it },
                label = { Text("Contraseña") }, leadingIcon = { Icon(Icons.Default.Lock, null) },
                visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = repetirContraseña, onValueChange = { repetirContraseña = it },
                label = { Text("Repetir Contraseña") }, leadingIcon = { Icon(Icons.Default.Lock, null) },
                visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = politicas, onCheckedChange = { politicas = it })
                Text("He leído las políticas de uso")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = terminos, onCheckedChange = { terminos = it })
                Text("Acepto términos y condiciones")
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("main") },
                enabled = politicas && terminos,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("Registrarse")
            }
        }
    }
}
