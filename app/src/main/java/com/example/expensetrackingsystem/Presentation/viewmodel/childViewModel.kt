package com.example.expensetrackingsystem.Presentation.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrackingsystem.data.repository.ChildRepository
import kotlinx.coroutines.launch


class ChildViewModel(application: Application) : AndroidViewModel(application) {

private  val repository = ChildRepository(application)

    var isLoading = mutableStateOf(false)
    var message = mutableStateOf("")


    fun addExpense(
        amount: Double,
        category: String,
        description: String,
        transactionDate: String
    ) {

        viewModelScope.launch {

            isLoading.value = true
            message.value = ""

            try {

                val response = repository.addExpense(
                    amount,
                    category,
                    description,
                    transactionDate
                )
                Log.d("TAG","EXPENSE RESPONSE ${response}")

                if (response.isSuccessful && response.body() != null) {
                    message.value = response.body()!!.message

                } else {

                    message.value = "Failed to add expense"

                }

            } catch (e: Exception) {

                message.value = e.message ?: "Error occurred"

            }

            isLoading.value = false

        }

    }

}