package com.example.expensetrackingsystem.data.model

data class LoginRequest(
    val email: String,
    val password: String
)

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val role: String,
    val parent_id: Int?
)

data class LoginResponse(
    val success: Boolean,
    val token: String,
    val user: User
)



data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val role: String
)

data class RegisterResponse(
    val success: Boolean,
    val message: String
)