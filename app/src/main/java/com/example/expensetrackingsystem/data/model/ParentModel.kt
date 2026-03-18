package com.example.expensetrackingsystem.data.model


data class ParentDashboardResponse(

    val totalChildren: Int,
    val totalBudget: Int,
    val totalSpent: Int,
    val totalCredit: Int

)

data class ChildrenResponse(
    val success: Boolean,
    val children: List<ChildApiModel>
)

data class ChildApiModel(
    val id: Int,
    val name: String,
    val email: String
)


data class CreateChildRequest(

    val name: String,
    val email: String,
    val password: String

)
data class CreateChildResponse(

    val success: Boolean,
    val message: String,
    val childId: Int?

)

data class TransactionModel(
    val id: Int,
    val amount: Int,
    val category: String,
    val description: String,
    val transaction_date: String
)

data class BudgetModel(
    val budget_limit: Int,
    val spent: Int,
    val credit_limit: Int,
    val credit_used: Int
)


data class TransactionsResponse(
    val success: Boolean,
    val transactions: List<TransactionModel>
)

data class BudgetResponse(
    val success: Boolean,
    val budget: BudgetModel?
)


data class AssignBudgetRequest(

    val child_id: Int,
    val total_budget: Int,
    val duration: String

)

data class AssignBudgetResponse(

    val success: Boolean,
    val message: String

)