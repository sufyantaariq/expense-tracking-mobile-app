package com.example.expensetrackingsystem.data.repository

import android.content.Context
import com.example.expensetrackingsystem.data.api.RetrofitClient
import com.example.expensetrackingsystem.data.model.LoginRequest
import com.example.expensetrackingsystem.data.model.LoginResponse
import com.example.expensetrackingsystem.data.model.RegisterRequest
import com.example.expensetrackingsystem.data.model.RegisterResponse

class AuthRepository(private  val context : Context) {

    suspend fun login(email: String, password: String): LoginResponse? {
        val api = RetrofitClient.getAuthApi(context)

        val response = api.login(
            LoginRequest(email, password)
        )

        if (response.isSuccessful) {
            return response.body()
        }

        return null
    }


    suspend fun register(
        name: String,
        email: String,
        password: String,
        role: String
    ): RegisterResponse? {
        val api = RetrofitClient.getAuthApi(context)

        val response = api.register(
            RegisterRequest(name, email, password, role)
        )

        if (response.isSuccessful) {
            return response.body()
        }

        return null
    }
}