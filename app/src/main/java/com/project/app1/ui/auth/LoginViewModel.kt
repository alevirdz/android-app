package com.project.app1.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.app1.data.auth.AuthRepository
import com.project.app1.data.auth.FakeAuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository = FakeAuthRepository()
) : ViewModel() {

    private val _loginUiState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginUiState: StateFlow<LoginState> = _loginUiState

    fun authenticateUser(userEmail: String, userPassword: String) {
        viewModelScope.launch {
            _loginUiState.value = LoginState.Loading

            try {
                authRepository.loginUser(
                    email = userEmail,
                    password = userPassword
                )
                _loginUiState.value = LoginState.Success

            } catch (exception: Exception) {
                _loginUiState.value = LoginState.Error(
                    errorMessage = exception.message ?: "Error al iniciar sesión"
                )
            }
        }
    }
}
