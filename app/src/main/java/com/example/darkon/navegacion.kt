package com.example.darkon

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun AppNavegacion(navController: NavHostController) {
    NavHost(navController, startDestination = "login") {
        composable("login") { Login(navController) }
        composable("register") { Registrarse(navController) }
        composable("main") { Principal(navController) }
        composable("settings") { AjustesAutomatico(navController) }
    }
}