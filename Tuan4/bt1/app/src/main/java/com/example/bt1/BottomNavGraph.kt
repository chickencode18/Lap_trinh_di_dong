package com.example.bt1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bt1.Model.BottomBarScreen
import com.example.bt1.Quanly.QuanlyScreen
import com.example.bt1.DsSach.DsSachScreen
import com.example.bt1.SV.SvScreen

@Composable
fun BottomNavGraph(navController: NavHostController,vm: MainScreenVM,modifier: Modifier = Modifier){

    NavHost(navController = navController, startDestination = BottomBarScreen.Quanly.route){
        composable(route = BottomBarScreen.Quanly.route) { QuanlyScreen(vm) }
        composable(route = BottomBarScreen.DsSach.route) { DsSachScreen(vm) }
        composable(route = BottomBarScreen.SV.route) { SvScreen(vm) }
    }
}