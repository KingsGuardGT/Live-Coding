package com.seucom.minierp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.seucom.minierp.ui.navigation.Login
import com.seucom.minierp.ui.navigation.Main
import com.seucom.minierp.ui.screen.login.LoginScreen
import com.seucom.minierp.ui.screen.main.MainScreen
import com.seucom.minierp.ui.theme.MiniERPTheme

@Composable
fun MiniERPApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    MiniERPTheme {
        Surface(
            modifier = modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            MiniERPNavHost(navController = navController)
        }
    }
}

@Composable
fun MiniERPNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Login.route
    ) {
        composable(route = Login.route) {
            LoginScreen(onLoginSuccess = {
                navController.navigateAndClearAllScreen(Main.route)
            })
        }
        composable(route = Main.route) {
            MainScreen()
        }
    }
}

fun NavHostController.navigateAndClearAllScreen(route: String) =
    this.navigate(route) {
        popUpTo(graph.id) { inclusive = true }
    }