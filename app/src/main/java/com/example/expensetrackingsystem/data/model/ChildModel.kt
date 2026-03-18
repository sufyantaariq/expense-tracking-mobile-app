package com.example.expensetrackingsystem.data.model

data class AddExpenseRequest(

    val amount: Double,
    val category: String,
    val description: String,
    val transaction_date: String

)
data class AddExpenseResponse(

    val success: Boolean,
    val message: String,
    val transactionId: Int?

)