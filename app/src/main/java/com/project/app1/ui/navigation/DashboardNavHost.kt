// DashboardScreen.kt
package com.project.app1.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.project.app1.ui.components.bottombar.BottomBarStyle
import com.project.app1.ui.components.bottombar.FloatingBottomBar
import com.project.app1.ui.components.bottombar.bottomBarItems
//Pantallas:
import com.project.app1.ui.dashboard.users.UsersDashboardScreen

object DashboardRoutes {
    const val HOME = "home_screen"
    const val CALENDAR = "calendar_screen"
    const val ADD = "add_screen"
    const val FILES = "files_screen"
    const val USERS = "users_screen"
}

@Composable
fun DashboardScreen( navController: NavHostController ) {

    val dashboardNavController = rememberNavController()

    Box(modifier = Modifier.fillMaxSize()) {

        DashboardNavHost(
            navController = dashboardNavController
        )

        DashboardFloatingBottomBar(
            navController = dashboardNavController,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 8.dp)
        )
    }
}

@Composable
private fun DashboardFloatingBottomBar( navController: NavHostController, modifier: Modifier = Modifier ) {
    FloatingBottomBar(
        items = bottomBarItems,
        style = BottomBarStyle(),
        modifier = modifier,
        onItemClick = { item ->
            navController.navigate(item.route) {
                launchSingleTop = true
                restoreState = true
            }
        }
    )
}

// Cambia las pantallas en la aplicación
@Composable
fun DashboardNavHost( navController: NavHostController,  startDestination: String = "home_screen" ) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(DashboardRoutes.HOME) { HomeDashboardScreen() }
        composable(DashboardRoutes.CALENDAR) { CalendarDashboardScreen() }
        composable(DashboardRoutes.ADD) { AddDashboardScreen() }
        composable(DashboardRoutes.FILES) { FilesDashboardScreen() }
        composable(DashboardRoutes.USERS) { UsersDashboardScreen() }
    }
}

// --- Pantallas para usar de prueba en el Dashboard ---
@Composable
fun HomeDashboardScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Aquí iría tu contenido de métricas y acciones
        androidx.compose.material3.Text("Home Dashboard", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun CalendarDashboardScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.material3.Text("Calendar Dashboard", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun AddDashboardScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.material3.Text("Add Dashboard", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun FilesDashboardScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.material3.Text("Files Dashboard", style = MaterialTheme.typography.headlineMedium)
    }
}

