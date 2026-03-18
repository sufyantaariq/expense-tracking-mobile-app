package com.example.expensetrackingsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.expensetrackingsystem.Presentation.Navigation.AppNavigation

import com.example.expensetrackingsystem.ui.theme.ExpensetrackingsystemTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExpensetrackingsystemTheme {
                AppNavigation()
            }
        }
    }
}

