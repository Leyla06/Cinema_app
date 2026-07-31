package com.example.android109_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.android109_jetpackcompose.presentation.navigation.BottomNavigation
import com.example.android109_jetpackcompose.presentation.navigation.NavGraph
import com.example.android109_jetpackcompose.presentation.ui.theme.Android109_JetpackComposeTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    private var navController: NavHostController? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android109_JetpackComposeTheme {
                val startDestination =
                    if (FirebaseAuth.getInstance().currentUser != null)
                        "home"
                    else
                        "welcome"
                val currentNavController = rememberNavController()
                navController = currentNavController
                NavGraph(
                    navHostController = currentNavController,
                    startDestination = startDestination
                )
                val navBackStackEntry by currentNavController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                val screensWithNavbar = listOf("home", "explore", "saved", "profile")
                val showNavbar = currentRoute in screensWithNavbar
                
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showNavbar) {
                            BottomNavigation(navController = currentNavController)
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NavGraph(navHostController = currentNavController, startDestination = startDestination)
                    }
                }
            }
        }
    }
}
