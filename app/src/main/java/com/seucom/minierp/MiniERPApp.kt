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
import com.seucom.minierp.ui.navigation.HilangBarangList
import com.seucom.minierp.ui.navigation.HilangBarangCreate
import com.seucom.minierp.ui.navigation.HilangBarangView
import org.koin.androidx.compose.koinViewModel
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangListScreen
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangCreateScreen
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangViewScreen
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangListViewModel
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangCreateViewModel
import com.seucom.minierp.ui.screen.hilangBarang.HilangBarangDetailViewModel
import com.seucom.minierp.ui.screen.login.LoginScreen
import com.seucom.minierp.ui.screen.main.MainScreen
import com.seucom.minierp.ui.theme.MiniERPTheme

@Composable
fun MiniERPApp(
    navController: NavHostController = rememberNavController()
) {
    MiniERPTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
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
            MainScreen(navController = navController)
        }
        composable(route = HilangBarangList.route) {
            val vm: HilangBarangListViewModel = koinViewModel()
            HilangBarangListScreen(
                viewModel = vm,
                onTransactionClick = { id ->
                    if (id.isNotBlank()) {
                        navController.navigate(HilangBarangView.createRoute(id))
                    }
                }
            )
        }
        composable(route = HilangBarangCreate.route) {
            val vm: HilangBarangCreateViewModel = koinViewModel()
            HilangBarangCreateScreen(
                viewModel = vm,
                onBack = { navController.popBackStack() },
                onTransactionCreated = { navController.popBackStack() },
                onSessionExpired = {
                    navController.navigateAndClearAllScreen(Login.route)
                }
            )
        }
        composable(route = HilangBarangView.route) { backStackEntry ->
            val vm: HilangBarangDetailViewModel = koinViewModel()
            val id = backStackEntry.arguments?.getString("transactionId") ?: ""
            HilangBarangViewScreen(viewModel = vm, transactionId = id, onBack = { navController.popBackStack() })
        }
    }
}

fun NavHostController.navigateAndClearAllScreen(route: String) =
    this.navigate(route) {
        popUpTo(graph.id) { inclusive = true }
    }