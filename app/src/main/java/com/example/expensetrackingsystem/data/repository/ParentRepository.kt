package com.example.expensetrackingsystem.data.repository

import android.content.Context
import com.example.expensetrackingsystem.data.api.RetrofitClient
import com.example.expensetrackingsystem.data.model.AssignBudgetRequest
import com.example.expensetrackingsystem.data.model.CreateChildRequest

class ParentRepository(private  val context: Context) {

    suspend fun getDashboard() =
        RetrofitClient.getParentApi(context = context).getDashboard()

    suspend fun getMyChildren() =
        RetrofitClient.getParentApi(context).getMyChildren()

    suspend fun createChild(
        name: String,
        email: String,
        password: String
    ) = RetrofitClient.getParentApi(context).createChild(
        CreateChildRequest(name, email, password)
    )

    suspend fun getChildTransactions(childId: Int) =
        RetrofitClient.getParentApi(context)
            .getChildTransactions(childId)


    suspend fun getChildBudget(childId: Int) =
        RetrofitClient.getParentApi(context)
            .getChildBudget(childId)

    suspend fun assignBudget(
        childId: Int,
        totalBudget: Int,
        duration: String
    ) = RetrofitClient.getParentApi(context).assignBudget(
        AssignBudgetRequest(
            childId,
            totalBudget,
            duration
        )
    )
}