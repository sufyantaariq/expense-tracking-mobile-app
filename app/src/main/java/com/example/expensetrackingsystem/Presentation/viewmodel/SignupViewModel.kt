package com.example.expensetrackingsystem.Presentation.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrackingsystem.data.repository.AuthRepository
import kotlinx.coroutines.launch

class SignupViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AuthRepository(application)

    var signupSuccess = mutableStateOf(false)
    var errorMessage = mutableStateOf("")

    fun register(
        name: String,
        email: String,
        password: String,
        role: String
    ) {

        viewModelScope.launch {

            try {

                val response = repository.register(
                    name,
                    email,
                    password,
                    role
                )

                if (response?.success == true) {
                    signupSuccess.value = true
                } else {
                    errorMessage.value = "Registration failed"
                }

            } catch (e: Exception) {
                errorMessage.value = "Server error"
            }

        }
    }
}