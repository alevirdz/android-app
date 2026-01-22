package com.project.app1.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.project.app1.ui.components.bottombar.*



@Composable
fun HomeDashboardScreen( navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Barra navegación flotante
        FloatingBottomBar(
            items = bottomBarItems,
            style = BottomBarStyle(),
            modifier = Modifier.align(Alignment.BottomCenter),
            onItemClick = { item ->
                navController.navigate(item.route) {
                    launchSingleTop = true
                    restoreState = true
                }
            }
        )
    }
}
