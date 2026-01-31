package com.example.perpus.view.uicontroller

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.perpus.view.HomeScreen
import com.example.perpus.view.route.DestinasiBuku
import com.example.perpus.view.route.DestinasiHome
import com.example.perpus.view.route.DestinasiKategori
import com.example.perpus.view.route.DestinasiPengarang


@Composable
fun PerpusApp(navController: NavHostController = rememberNavController(),
              modifier: Modifier) {
    HostNavigasi(navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(navController = navController,
        startDestination = DestinasiHome.route,
        modifier = Modifier) {
        composable(DestinasiHome.route){
            HomeScreen(
                navigateToBuku = {navController.navigate(DestinasiBuku.route)},
                navigateToKategori = {navController.navigate(DestinasiKategori.route)},
                navigateToPengarang = {navController.navigate(DestinasiPengarang.route)}
            )
        }
    }
}