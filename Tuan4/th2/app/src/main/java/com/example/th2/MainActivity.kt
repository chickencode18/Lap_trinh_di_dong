package com.example.th2

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.th2.ui.theme.SplashScreen
import com.example.th2.ui.theme.StartScreen

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val nav = rememberNavController()
            NavHost(navController = nav, startDestination = Routes.Splash, builder = {
                composable(Routes.Splash) { SplashScreen { nav.navigate(Routes.Start){popUpTo(0)}}}
                composable(Routes.Start) { StartScreen { nav.navigate(Routes.Home){popUpTo(0)}}}
            })
        }
    }
}