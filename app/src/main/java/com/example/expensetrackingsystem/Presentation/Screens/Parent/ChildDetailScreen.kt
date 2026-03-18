package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetrackingsystem.Presentation.viewmodel.ParentViewModel

data class ChildTransaction(
    val title: String,
    val amount: Int,
    val date: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChildDetailScreen(

    onBack: () -> Unit,
    viewModel: ParentViewModel = viewModel()
) {

    val transactions = viewModel.transactions
    val budget by viewModel.budget
    val isLoading by viewModel.isLoading

    var spendingEnabled by remember { mutableStateOf(true) }
    var creditEnabled by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {

        if (viewModel.selectedChildId.value != null) {
            viewModel.loadChildData(viewModel.selectedChildId.value!!)
        } else {
            viewModel.loadChildData(0)
        }


    }

    Scaffold(
        topBar = {

            TopAppBar(
                title = { Text("Child Monitoring") },

                navigationIcon = {
                    IconButton(onClick = {
                        viewModel.clearSelectedChild()
                        onBack()
                    }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }

    ) { padding ->

        if (isLoading) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator()

            }

            return@Scaffold
        }

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(18.dp)

        ) {

            /* PROFILE HEADER */

            item {

                Card(
                    shape = RoundedCornerShape(20.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1976D2)
                    ),

                    modifier = Modifier.fillMaxWidth()

                ) {

                    Column(

                        modifier = Modifier.padding(20.dp),

                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {

                        Box(

                            modifier = Modifier
                                .size(70.dp)
                                .background(Color.White, CircleShape),

                            contentAlignment = Alignment.Center

                        ) {

                            Text(
                                viewModel.selectedChildName.value.first().toString(),

                                fontWeight = FontWeight.Bold,

                                color = Color(0xFF1976D2)

                            )

                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            viewModel.selectedChildName.value,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Text(
                            "Active Account",
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }

                }

            }

            /* BUDGET */

            item {

                SectionTitle("Budget Overview")

                BudgetDetailCard(
                    budget = budget?.budget_limit ?: 0,
                    spent = budget?.spent ?: 0
                )

            }

            /* CREDIT */

            item {

                SectionTitle("Credit Overview")

                CreditDetailCard(
                    limit = budget?.credit_limit ?: 0,
                    used = budget?.credit_used ?: 0
                )

            }

            /* TRANSACTIONS */

            item {
                SectionTitle("Recent Transactions")
            }

            if (transactions.isEmpty()) {

                item {

                    Text(
                        "No transactions found",
                        color = Color.Gray
                    )

                }

            } else {

                items(transactions) { transaction ->

                    TransactionItemCard(
                        ChildTransaction(
                            title = transaction.description,
                            amount = transaction.amount,
                            date = transaction.transaction_date
                        )
                    )

                }

            }

            /* CONTROL PANEL */

            item {

                SectionTitle("Control Panel")

                ControlSwitchCard(
                    icon = Icons.Default.Block,
                    title = "Enable Spending",
                    checked = spendingEnabled,
                    onCheckedChange = { spendingEnabled = it }
                )

                ControlSwitchCard(
                    icon = Icons.Default.CreditCard,
                    title = "Enable Credit",
                    checked = creditEnabled,
                    onCheckedChange = { creditEnabled = it }
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Icon(Icons.Default.Edit, null)

                    Spacer(modifier = Modifier.width(6.dp))

                    Text("Adjust Budget")

                }

            }

            item { Spacer(modifier = Modifier.height(20.dp)) }

        }

    }

}

/* COMPONENTS */

@Composable
fun BudgetDetailCard(budget: Int, spent: Int) {

    val progress = if (budget > 0) spent.toFloat() / budget else 0f

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Rs. $spent / Rs. $budget")
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF4CAF50)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text("Remaining: Rs. ${budget - spent}")
        }
    }
}

@Composable
fun CreditDetailCard(limit: Int, used: Int) {

    val progress = if (limit > 0) used.toFloat() / limit else 0f

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Rs. $used / Rs. $limit")
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFFF9800)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text("Remaining Credit: Rs. ${limit - used}")
        }
    }
}

@Composable
fun TransactionItemCard(transaction: ChildTransaction) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(transaction.title, fontWeight = FontWeight.SemiBold)
                Text(transaction.date, color = Color.Gray)
            }
            Text(
                "- Rs. ${transaction.amount}",
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ControlSwitchCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null)
                Spacer(modifier = Modifier.width(12.dp))
                Text(title, fontWeight = FontWeight.SemiBold)
            }

            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange
            )
        }
    }
}

