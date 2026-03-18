package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentCreditManagementScreen(
    childName: String = "Ali Jr"
) {

    var creditLimit by remember { mutableStateOf("3000") }
    var creditEnabled by remember { mutableStateOf(true) }

    val creditUsed = 2100
    val progress = creditUsed.toFloat() / creditLimit.toFloat().coerceAtLeast(1f)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Credit Management") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            /* CHILD INFO */

            Text("Managing Credit For:")
            AssistChip(
                onClick = {},
                label = { Text(childName) }
            )

            /* CREDIT LIMIT INPUT */

            SectionTitle("Set Credit Limit")

            OutlinedTextField(
                value = creditLimit,
                onValueChange = { creditLimit = it },
                label = { Text("Credit Limit") },
                leadingIcon = { Icon(Icons.Default.CreditCard, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            /* CREDIT STATUS */

            Card(
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Enable Credit", fontWeight = FontWeight.SemiBold)
                    Switch(
                        checked = creditEnabled,
                        onCheckedChange = { creditEnabled = it }
                    )
                }
            }

            /* CREDIT USAGE */

            SectionTitle("Credit Usage")

            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text("Used: Rs. $creditUsed / Rs. $creditLimit")

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = progress.coerceAtMost(1f),
                        modifier = Modifier.fillMaxWidth(),
                        color = if (progress > 1f) Color.Red else Color(0xFFFF9800)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        "Remaining: Rs. ${creditLimit.toIntOrNull()?.minus(creditUsed) ?: 0}",
                        color = Color.Gray
                    )
                }
            }

            /* ACTION BUTTONS */

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Save, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Update Credit Limit")
            }

            OutlinedButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.RestartAlt, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Reset Credit Usage")
            }

            /* CREDIT HISTORY */

            SectionTitle("Credit History")

            CreditHistoryItem("Online Shopping", 500, "12 Mar")
            CreditHistoryItem("Clothes", 800, "10 Mar")
            CreditHistoryItem("Snacks", 300, "08 Mar")

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

/* HISTORY ITEM */

@Composable
fun CreditHistoryItem(
    title: String,
    amount: Int,
    date: String
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(date, color = Color.Gray)
            }
            Text(
                "- Rs. $amount",
                color = Color(0xFFFF9800),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

