package com.project.app1.ui.dashboard.users

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Modelo de usuario
data class User(val name: String, val email: String, val role: String)

// ViewModel profesional con simulación de carga
class UsersViewModel : ViewModel() {

    var usersList by mutableStateOf<List<User>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {
        // Simula carga de datos desde API
        viewModelScope.launch {
            delay(1500) // espera simulando request
            usersList = listOf(
                User("Juan Perez", "juan@example.com", "Admin"),
                User("Maria Lopez", "maria@example.com", "User"),
                User("Carlos Díaz", "carlos@example.com", "User")
            )
            isLoading = false
        }
    }
}
