package com.example.th1

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.th1.auth.LoginScreen
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.ktx.Firebase
import com.google.firebase.messaging.ktx.messaging


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalPermissionsApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val openDialog = remember { mutableStateOf(false) }
            val notificationPermissionState = rememberPermissionState(permission = android.Manifest.permission.POST_NOTIFICATIONS)

            if (openDialog.value){
                RequestNotificationPermissionDialog(
                    openDialog = openDialog,
                    permissionState = notificationPermissionState
                )
            }
            LaunchedEffect(key1 = Unit) {
                if (notificationPermissionState.status.isGranted || Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU){
                    Firebase.messaging.subscribeToTopic("Tutorial")
                } else openDialog.value = true
            }

            val nav = rememberNavController()
            val start = if (FirebaseAuth.getInstance().currentUser == null) "login" else "profile"

            NavHost(navController = nav, startDestination = start) {
                composable("login") {
                    LoginScreen(onSignedIn = {
                        nav.navigate("smarttasks_home") {
                            popUpTo("login") { inclusive = true }
                        }
                    })
                }
                composable("profile") {
                    ProfileScreen(onBackToLogin = {
                        FirebaseAuth.getInstance().signOut()
                        nav.navigate("login") {
                            popUpTo(0) { inclusive = true }
                        }
                    })
                }
                composable("smarttasks_home") {
                    com.example.th1.smarttasks.ui.home.HomeScreen(
                        onOpen = { id -> nav.navigate("smarttasks_detail/$id") }
                    )
                }

                // 3) SmartTasks – Detail
                composable("smarttasks_detail/{id}") { backStack ->
                    val id = backStack.arguments?.getString("id") ?: return@composable
                    com.example.th1.smarttasks.ui.detail.DetailScreen(
                        taskId = id,
                        onBack = { nav.popBackStack() },
                        onDeleted = { nav.popBackStack() }   // xóa xong quay về List
                    )
                }
            }
        }
        retrieveToken()
    }
    private fun retrieveToken() {
        Firebase.messaging.token.addOnCompleteListener {
            if (it.isSuccessful){
                val token = it.result
                Log.d("FCM token", token)
            }
        }
    }
}
