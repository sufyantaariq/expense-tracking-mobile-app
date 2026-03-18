package com.example.expensetrackingsystem.data.api


import com.example.expensetrackingsystem.data.model.AssignBudgetRequest
import com.example.expensetrackingsystem.data.model.AssignBudgetResponse
import com.example.expensetrackingsystem.data.model.BudgetResponse
import com.example.expensetrackingsystem.data.model.ChildrenResponse
import com.example.expensetrackingsystem.data.model.CreateChildRequest
import com.example.expensetrackingsystem.data.model.CreateChildResponse
import com.example.expensetrackingsystem.data.model.ParentDashboardResponse
import com.example.expensetrackingsystem.data.model.TransactionsResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ParentApi {

    @GET("api/parent/dashboard")
    suspend fun getDashboard(): Response<ParentDashboardResponse>
    @GET("api/parent/my-children")
    suspend fun getMyChildren(): Response<ChildrenResponse>

    @POST("api/parent/create-child")
    suspend fun createChild(
        @Body request: CreateChildRequest
    ): Response<CreateChildResponse>


    @GET("api/parent/child-transactions/{childId}")
    suspend fun getChildTransactions(
        @Path("childId") childId: Int
    ): Response<TransactionsResponse>


    @GET("api/parent/child-budget/{childId}")
    suspend fun getChildBudget(
        @Path("childId") childId: Int
    ): Response<BudgetResponse>

    @POST("api/parent/assign-budget")
    suspend fun assignBudget(
        @Body request: AssignBudgetRequest
    ): Response<AssignBudgetResponse>
}