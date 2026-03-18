package com.example.expensetrackingsystem.Presentation.Screens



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

data class CreditTransaction(
    val title: String,
    val amount: Int,
    val date: String,
    val isRepayment: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreditHistoryScreen() {

    val limit = 3000
    val used = 2100
    val transactions = listOf(
        CreditTransaction("Online Purchase", 1200, "12 Mar", false),
        CreditTransaction("Groceries", 900, "10 Mar", false),
        CreditTransaction("Repayment", 500, "05 Mar", true)
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Credit Details") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            CreditCardModern(limit, used)

            Spacer(modifier = Modifier.height(20.dp))

            Text("Credit History", fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn {
                items(transactions) { transaction ->
                    CreditTransactionItem(transaction)
                }
            }
        }
    }
}

@Composable
fun CreditTransactionItem(transaction: CreditTransaction) {

    val color =
        if (transaction.isRepayment) Color(0xFF4CAF50)
        else Color(0xFFF44336)

    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(transaction.title, fontWeight = FontWeight.Bold)
                Text(transaction.date)
            }

            Text(
                text = if (transaction.isRepayment)
                    "+ Rs. ${transaction.amount}"
                else "- Rs. ${transaction.amount}",
                color = color,
                fontWeight = FontWeight.Bold
            )
        }
    }
}