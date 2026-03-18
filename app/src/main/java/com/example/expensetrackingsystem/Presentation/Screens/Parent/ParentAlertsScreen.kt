package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class ParentAlert(
    val id: Int,
    val childName: String,
    val message: String,
    val isResolved: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentAlertsScreen() {

    var alerts by remember {
        mutableStateOf(
            listOf(
                ParentAlert(1, "Sara Jr", "Exceeded monthly budget by Rs. 500"),
                ParentAlert(2, "Ali Jr", "Used 90% of credit limit"),
                ParentAlert(3, "Sara Jr", "Unusual spending pattern detected")
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alerts & Violations") }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            /* SUMMARY */

            item {
                AlertSummaryCard(
                    totalAlerts = alerts.count { !it.isResolved }
                )
            }

            /* ACTIVE ALERTS */

            item {
                SectionTitle("Active Alerts")
            }

            items(alerts.filter { !it.isResolved }) { alert ->
                AlertItemCard(
                    alert = alert,
                    onApprove = {
                        alerts = alerts.map {
                            if (it.id == alert.id)
                                it.copy(isResolved = true)
                            else it
                        }
                    },
                    onReject = {
                        alerts = alerts.map {
                            if (it.id == alert.id)
                                it.copy(isResolved = true)
                            else it
                        }
                    }
                )
            }

            /* AI WARNINGS */

            item {
                SectionTitle("AI Insights")
            }

            item {
                AIWarningCard("Family spending increased by 18% this month.")
            }

            item {
                AIWarningCard("Sara Jr has unusual weekend spending behavior.")
            }

            /* RESOLVED */

            item {
                SectionTitle("Resolved Alerts")
            }

            items(alerts.filter { it.isResolved }) { alert ->
                ResolvedAlertCard(alert)
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

/* SUMMARY CARD */

@Composable
fun AlertSummaryCard(totalAlerts: Int) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFEBEE)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Warning, null, tint = Color.Red)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text("Active Alerts", fontWeight = FontWeight.Bold)
                Text("$totalAlerts Alerts Require Attention")
            }
        }
    }
}

/* ACTIVE ALERT CARD */

@Composable
fun AlertItemCard(
    alert: ParentAlert,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(alert.childName, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(4.dp))

            Text(alert.message, color = Color.Red)

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onApprove,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {
                    Icon(Icons.Default.CheckCircle, null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Approve")
                }

                OutlinedButton(
                    onClick = onReject
                ) {
                    Icon(Icons.Default.Close, null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Reject")
                }
            }
        }
    }
}

/* AI WARNING CARD */

@Composable
fun AIWarningCard(message: String) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF3E0)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.AutoGraph, null, tint = Color(0xFFFF9800))
            Spacer(modifier = Modifier.width(10.dp))
            Text(message)
        }
    }
}

/* RESOLVED ALERT */

@Composable
fun ResolvedAlertCard(alert: ParentAlert) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE8F5E9)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50))
            Spacer(modifier = Modifier.width(10.dp))
            Text("${alert.childName}: ${alert.message}")
        }
    }
}

/* SECTION TITLE */

