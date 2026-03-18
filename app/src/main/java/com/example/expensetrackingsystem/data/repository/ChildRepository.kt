package com.example.expensetrackingsystem.data.repository

import android.content.Context
import com.example.expensetrackingsystem.data.api.RetrofitClient
import com.example.expensetrackingsystem.data.model.AddExpenseRequest

class ChildRepository(private  val context: Context) {



    suspend fun addExpense(
        amount: Double,
        category: String,
        description: String,
        transactionDate: String
    ) = RetrofitClient.getChildApi(context).addExpense(
        AddExpenseRequest(
            amount,
            category,
            description,
            transactionDate
        )
    )
}