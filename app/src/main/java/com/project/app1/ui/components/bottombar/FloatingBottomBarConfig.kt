// FloatingBottomBarConfig.kt
package com.project.app1.ui.components.bottombar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector


data class BottomBarItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)

data class BottomBarStyle(
    val backgroundColor: Color = Color.White.copy(alpha = 0.3f),
    val blurRadius: Float = 20f //Opcional
)

val bottomBarItems = listOf(
    BottomBarItem("Home", Icons.Filled.Home, "home_screen"),
    BottomBarItem("Calendar", Icons.Filled.Event, "calendar_screen"),
    BottomBarItem("Add", Icons.Filled.Add, "add_screen"),
    BottomBarItem("Files", Icons.Filled.InsertDriveFile, "files_screen"),
    BottomBarItem("Users", Icons.Filled.Group, "users_screen")
)
