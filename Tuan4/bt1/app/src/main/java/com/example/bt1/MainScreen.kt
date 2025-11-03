package com.example.bt1

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.bt1.Model.BottomBarScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen(){
    val nav = rememberNavController()
    val vm: MainScreenVM = androidx.lifecycle.viewmodel.compose.viewModel()
    val screens = listOf(
        BottomBarScreen.Quanly,
        BottomBarScreen.DsSach,
        BottomBarScreen.SV,
    )
    Scaffold(
        bottomBar = {
            NavigationBar {
                val backStackEntry by nav.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route
                screens.forEach { d ->
                    NavigationBarItem(
                        selected = currentRoute == d.route,
                        onClick = {
                            if (currentRoute != d.route) {
                                nav.navigate(d.route) { launchSingleTop = true }
                            }
                        },
                        icon = { Icon(painter = painterResource(id = d.icon), contentDescription = d.label) },
                        label = { Text(d.label) }
                    )
                }
            }
        }

    ) { innerPadding ->
        BottomNavGraph(navController = nav,vm = vm, modifier = Modifier.padding(innerPadding))
    }
}

@Preview(showBackground = true)
@Composable
fun Preview(){
    MainScreen()
}