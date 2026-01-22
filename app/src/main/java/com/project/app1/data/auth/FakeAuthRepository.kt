package com.project.app1.data.auth

import com.project.app1.data.models.User
import kotlinx.coroutines.delay

class FakeAuthRepository : AuthRepository {

    override suspend fun loginUser(email: String, password: String): User {
        delay(1200)

        if (email == "test@gmail.com" && password == "123") {
            return User(
                id = 1,
                name = "Demo User",
                email = email
            )
        }

        throw IllegalArgumentException("Correo o contraseña incorrectos")
    }
}
