package com.example.expensetrackingsystem.Presentation.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.example.expensetrackingsystem.data.local.TokenManager
import com.example.expensetrackingsystem.data.repository.AuthRepository

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AuthRepository(application)
    private val tokenManager = TokenManager(application)

    var loginSuccess = mutableStateOf(false)
    var errorMessage = mutableStateOf("")

    fun login(email: String, password: String) {

        viewModelScope.launch {

            try {

                val response = repository.login(email, password)

                if (response?.success == true) {
                    tokenManager.saveToken(response.token)

                    loginSuccess.value = true
                } else {
                    errorMessage.value = "Invalid credentials"
                }

            } catch (e: Exception) {
                errorMessage.value = "Server error"
            }

        }
    }
}