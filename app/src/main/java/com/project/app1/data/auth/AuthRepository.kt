package com.project.app1.data.auth

import com.project.app1.data.models.User

interface AuthRepository {
    suspend fun loginUser(email: String, password: String): User
}
