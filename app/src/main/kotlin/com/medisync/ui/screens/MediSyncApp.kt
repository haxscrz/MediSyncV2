package com.medisync.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Pill
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.OndemandVideo
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class NavItem(val route: String, val icon: ImageVector, val label: String) {
    object Home : NavItem("home", Icons.Default.Home, "Home")
    object Tracker : NavItem("tracker", Icons.Default.Pill, "Tracker")
    object Pharmacy : NavItem("pharmacy", Icons.Default.LocalPharmacy, "Pharmacy")
    object Health : NavItem("health", Icons.Default.OndemandVideo, "Health")
    object Profile : NavItem("profile", Icons.Default.Person, "Profile")
}

@Composable
fun MediSyncApp() {
    val navController = rememberNavController()
    var selectedTab by remember { mutableStateOf(NavItem.Home.route) }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                listOf(
                    NavItem.Home,
                    NavItem.Tracker,
                    NavItem.Pharmacy,
                    NavItem.Health,
                    NavItem.Profile
                ).forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = selectedTab == item.route,
                        onClick = {
                            selectedTab = item.route
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            AppNavHost(navController)
        }
    }
}

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = NavItem.Home.route) {
        composable(NavItem.Home.route) {
            HomeScreen()
        }
        composable(NavItem.Tracker.route) {
            TrackerScreen()
        }
        composable(NavItem.Pharmacy.route) {
            PharmacyScreen()
        }
        composable(NavItem.Health.route) {
            HealthScreen()
        }
        composable(NavItem.Profile.route) {
            ProfileScreen()
        }
    }
}
