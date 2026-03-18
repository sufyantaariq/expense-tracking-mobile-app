package com.example.expensetrackingsystem.Presentation.Screens.Child

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class TransactionModel(
    val title: String,
    val amount: Int,
    val date: String,
    val isCredit: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChildTransactionScreen() {

    val transactions = listOf(
        TransactionModel("Groceries", 1200, "12 Mar 2024", false),
        TransactionModel("Online Shopping", 2500, "10 Mar 2024", true),
        TransactionModel("Snacks", 500, "09 Mar 2024", false)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Transactions") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // Financial Summary Card
            FinancialSummaryCard()

            Spacer(modifier = Modifier.height(16.dp))

            // Search Field (UI only)
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Search transactions...") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Recent Transactions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(transactions) { transaction ->
                    TransactionItem(transaction)
                }
            }
        }
    }
}

@Composable
fun FinancialSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF6FF))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            SummaryItem("Income", "Rs. 10,000", Color(0xFF4CAF50))
            SummaryItem("Expense", "Rs. 4,200", Color(0xFFF44336))
            SummaryItem("Balance", "Rs. 5,800", Color(0xFF2196F3))
        }
    }
}

@Composable
fun SummaryItem(title: String, amount: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, style = MaterialTheme.typography.bodySmall)
        Text(
            amount,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
fun TransactionItem(transaction: TransactionModel) {

    val amountColor =
        if (transaction.isCredit) Color(0xFFFF9800) else Color(0xFFF44336)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = amountColor.copy(alpha = 0.15f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = transaction.title.first().toString(),
                        fontWeight = FontWeight.Bold,
                        color = amountColor
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        transaction.title,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        transaction.date,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Text(
                text = if (transaction.isCredit)
                    "+ Rs. ${transaction.amount}"
                else
                    "- Rs. ${transaction.amount}",
                color = amountColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}