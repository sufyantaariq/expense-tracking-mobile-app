package com.example.expensetrackingsystem.data.api

import com.example.expensetrackingsystem.data.model.LoginRequest
import com.example.expensetrackingsystem.data.model.LoginResponse
import com.example.expensetrackingsystem.data.model.RegisterRequest
import com.example.expensetrackingsystem.data.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>


    @POST("api/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<RegisterResponse>
}