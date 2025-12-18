package com.example.ceptebutce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ceptebutce.data.repository.AuthRepository
import com.example.ceptebutce.feature.addexpense.AddExpenseScreen
import com.example.ceptebutce.feature.auth.LoginScreen
import com.example.ceptebutce.feature.home.HomeScreen
import com.example.ceptebutce.ui.theme.CepteButceAppTheme
import com.example.ceptebutce.util.NetworkMonitor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val appContainer = (application as CepteButceApplication).container
        val networkMonitor = NetworkMonitor(this)

        setContent {
            val isUserLoggedIn by AuthRepository.isUserLoggedIn.collectAsState()
            val isConnected by networkMonitor.isConnected.collectAsState()
            
            CepteButceAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val startDestination = if (isUserLoggedIn) "home" else "login"

                    NavHost(navController = navController, startDestination = startDestination) {
                        composable("login") {
                            LoginScreen(
                                onLoginSuccess = {
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                }
                            )
                        }
                        composable("home") {
                            HomeScreen(
                                repository = appContainer.expenseRepository,
                                onAddClick = { navController.navigate("add_expense") },
                                isConnected = isConnected
                            )
                        }
                        composable("add_expense") {
                            AddExpenseScreen(
                                repository = appContainer.expenseRepository,
                                onExpenseAdded = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
