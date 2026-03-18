package com.example.expensetrackingsystem.Presentation.Screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class AlertModel(
    val title: String,
    val description: String,
    val type: AlertType
)

enum class AlertType { WARNING, INFO, CRITICAL }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartAlertsScreen() {

    val alerts = listOf(
        AlertModel("Budget Warning", "You have used 85% of your monthly budget.", AlertType.WARNING),
        AlertModel("Credit Alert", "Credit usage reached 75% of limit.", AlertType.CRITICAL),
        AlertModel("Weekly Summary", "You spent Rs. 3,200 this week.", AlertType.INFO),
        AlertModel("Bill Reminder", "Electricity bill due in 3 days.", AlertType.WARNING)
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Smart Alerts") })
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(alerts) { alert ->
                AlertItem(alert)
            }
        }
    }
}

@Composable
fun AlertItem(alert: AlertModel) {

    val color = when (alert.type) {
        AlertType.INFO -> Color(0xFF2196F3)
        AlertType.WARNING -> Color(0xFFFF9800)
        AlertType.CRITICAL -> Color(0xFFF44336)
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = null,
                tint = color
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(alert.title, fontWeight = FontWeight.Bold)
                Text(alert.description)
            }
        }
    }
}