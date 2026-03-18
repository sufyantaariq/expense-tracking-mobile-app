package com.example.expensetrackingsystem.Presentation.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrackingsystem.Presentation.Screens.ChildModel
import com.example.expensetrackingsystem.data.model.BudgetModel
import com.example.expensetrackingsystem.data.model.ChildApiModel
import com.example.expensetrackingsystem.data.model.TransactionModel
import com.example.expensetrackingsystem.data.repository.ParentRepository
import kotlinx.coroutines.launch
import kotlin.math.log

class ParentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ParentRepository(application)
    var children = mutableStateListOf<ChildModel>()

    var childrenCount = mutableStateOf(0)
    var totalBudget = mutableStateOf(0)
    var totalSpent = mutableStateOf(0)
    var totalCredit = mutableStateOf(0)
    var isLoading = mutableStateOf(false)
    var message = mutableStateOf("")


    var transactions = mutableStateListOf<TransactionModel>()
    var budget = mutableStateOf<BudgetModel?>(null)
    var isLoadingChildData = mutableStateOf(false)

    var selectedChildId = mutableStateOf<Int?>(null)
    var selectedChildName = mutableStateOf("")





    fun selectChild(id: Int, name: String) {
        selectedChildId.value = id
        selectedChildName.value = name
    }

    fun clearSelectedChild() {
        selectedChildId.value = null
        selectedChildName.value = ""
    }
    fun loadDashboard() {

        viewModelScope.launch {

            try {

                val response = repository.getDashboard()

                if (response.isSuccessful && response.body() != null) {

                    val data = response.body()!!

                    childrenCount.value = data.totalChildren
                    totalBudget.value = data.totalBudget
                    totalSpent.value = data.totalSpent
                    totalCredit.value = data.totalCredit
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadChildren() {

        viewModelScope.launch {

            isLoading.value = true

            try {

                val response = repository.getMyChildren()
                Log.d("MyTag", "${response}")

                if (response.isSuccessful && response.body() != null) {

                    children.clear()

                    val apiChildren = response.body()!!.children

                    children.addAll(

                        apiChildren.map {

                            ChildModel(
                                id = it.id,
                                name = it.name,
                                email = it.email
                            )

                        }

                    )

                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

            isLoading.value = false
        }
    }



    fun createChild(
        name: String,
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            isLoading.value = true
            message.value = ""

            try {

                val response = repository.createChild(name, email, password)
                Log.d("MyTag", "${response}")

                if (response.isSuccessful && response.body() != null) {

                    if (response.body()!!.success) {

                        message.value = "Child created successfully"
                        onSuccess()

                    } else {

                        message.value = response.body()!!.message
                    }

                } else {

                    message.value = "Failed to create child"
                }

            } catch (e: Exception) {

                message.value = e.message ?: "Error occurred"

            }

            isLoading.value = false
        }
    }




    fun loadChildData(childId: Int) {

        viewModelScope.launch {

            isLoadingChildData.value = true

            try {

                val transactionResponse =
                    repository.getChildTransactions(childId)

                if (transactionResponse.isSuccessful) {

                    transactions.clear()

                    transactionResponse.body()?.transactions?.let {
                        transactions.addAll(it)
                    }
                }

                val budgetResponse =
                    repository.getChildBudget(childId)
             Log.d("TAG","Budget Response ${budgetResponse.body()?.budget}")
                if (budgetResponse.isSuccessful) {

                    budget.value = budgetResponse.body()?.budget
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

            isLoadingChildData.value = false
        }
    }


    fun assignBudget(
        childId: Int,
        totalBudget: Int,
        duration: String
    ) {

        viewModelScope.launch {

            isLoading.value = true
            message.value = ""

            try {

                val response = repository.assignBudget(
                    childId,
                    totalBudget,
                    duration
                )

                if (response.isSuccessful && response.body() != null) {

                    message.value = response.body()!!.message

                } else {

                    message.value = "Failed to assign budget"

                }

            } catch (e: Exception) {

                message.value = e.message ?: "Error occurred"

            }

            isLoading.value = false

        }

    }
}
