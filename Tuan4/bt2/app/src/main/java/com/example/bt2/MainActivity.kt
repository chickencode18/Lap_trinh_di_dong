package com.example.bt2

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val nav = rememberNavController()
            val vm : ForgotView = viewModel()
            NavHost(navController = nav, startDestination = Routes.Email, builder = {
                composable(Routes.Email){ EmailScreen(nav = nav,vm = vm) }
                composable(Routes.Otp) { OTPScreen(nav = nav, vm = vm) }
                composable(Routes.Password) { PasswordScreen(nav = nav , vm = vm)}
                composable (Routes.Confirm) { ConfirmScreen(nav = nav, vm = vm) }
            })
        }
    }
}

