package com.project.app1.ui.auth

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    object Success : LoginState()
    data class Error(val errorMessage: String) : LoginState()
}
