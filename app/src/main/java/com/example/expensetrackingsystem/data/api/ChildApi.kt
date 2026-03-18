package com.example.expensetrackingsystem.data.api

import com.example.expensetrackingsystem.data.model.AddExpenseRequest
import com.example.expensetrackingsystem.data.model.AddExpenseResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface  ChildApi{

    @POST("api/child/expense")
    suspend fun addExpense(
        @Body request: AddExpenseRequest
    ): Response<AddExpenseResponse>
}
