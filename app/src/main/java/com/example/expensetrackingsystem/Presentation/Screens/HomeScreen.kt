package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import com.example.expensetrackingsystem.Presentation.viewmodel.LoginViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onLogoutClick: () -> Unit,
    navigateToAddExpense: () -> Unit
) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
   val    viewModel: LoginViewModel = androidx.lifecycle.viewmodel.compose.viewModel()

    LaunchedEffect(Unit) {
    viewModel.loginSuccess.value=false
}
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ProfessionalDrawer {
                if (it == "Logout") onLogoutClick()
            }
        }
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Smart Finance Dashboard") },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, null)
                        }
                    }
                )
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {

                BalanceCard(
                    balance = 45200,
                    income = 15000,
                    expense = 9800
                )

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Budget Status")

                BudgetCard(
                    total = 5000,
                    spent = 3200
                )

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Credit Overview")

                CreditCardModern(
                    limit = 3000,
                    used = 2100
                )

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("AI Insights")

                InsightCardModern(
                    "You are close to exceeding your food budget. Try reducing dining out."
                )

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Quick Actions")

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    DashboardAction("Add", Icons.Default.Add) {
                        navigateToAddExpense()
                    }

                    DashboardAction("Reports", Icons.Default.Assessment)

                    DashboardAction("Goals", Icons.Default.Flag)
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

/* ---------------- DRAWER ---------------- */

@Composable
fun ProfessionalDrawer(onItemClick: (String) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(280.dp)
            .background(Color.White)
            .systemBarsPadding()
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0D47A1))
                .padding(24.dp)
        ) {
            Column {
                Text(
                    "Expense Tracker",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Smart Finance Manager",
                    color = Color.White.copy(alpha = 0.85f),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            DrawerItem("Dashboard", Icons.Default.Home, onItemClick)
            DrawerItem("Transactions", Icons.Default.List, onItemClick)
            DrawerItem("Budgets", Icons.Default.AttachMoney, onItemClick)
            DrawerItem("Reports", Icons.Default.BarChart, onItemClick)
            DrawerItem("AI Insights", Icons.Default.AutoGraph, onItemClick)
            DrawerItem("Parental Control", Icons.Default.Group, onItemClick)
            DrawerItem("Settings", Icons.Default.Settings, onItemClick)
        }

        Divider()

        DrawerItem(
            title = "Logout",
            icon = Icons.Default.Logout,
            onItemClick = onItemClick,
            isLogout = true
        )
    }
}

@Composable
fun DrawerItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onItemClick: (String) -> Unit,
    isLogout: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(title) }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = if (isLogout) Color.Red else Color.DarkGray
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            color = if (isLogout) Color.Red else Color.Black
        )
    }
}

/* ---------------- BALANCE CARD ---------------- */

@Composable
fun BalanceCard(balance: Int, income: Int, expense: Int) {

    Card(
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0D47A1))
    ) {
        Column(modifier = Modifier.padding(22.dp)) {

            Text(
                "Available Balance",
                color = Color.White.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                "Rs. $balance",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                FinancialStat("Income", income, Color(0xFF4CAF50))
                FinancialStat("Expense", expense, Color(0xFFF44336))
            }
        }
    }
}

@Composable
fun FinancialStat(title: String, amount: Int, color: Color) {
    Column {
        Text(title, color = Color.White.copy(alpha = 0.7f))
        Text(
            "Rs. $amount",
            color = color,
            fontWeight = FontWeight.Bold
        )
    }
}

/* ---------------- BUDGET CARD ---------------- */

@Composable
fun BudgetCard(total: Int, spent: Int) {

    val progress = spent.toFloat() / total
    val color = when {
        progress < 0.6f -> Color(0xFF4CAF50)
        progress < 0.85f -> Color(0xFFFF9800)
        else -> Color(0xFFF44336)
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {

            Text("Rs. $spent / Rs. $total")

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = progress,
                color = color,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                "Remaining: Rs. ${total - spent}",
                color = color,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

/* ---------------- CREDIT CARD ---------------- */

@Composable
fun CreditCardModern(limit: Int, used: Int) {

    val progress = used.toFloat() / limit
    val color = when {
        progress < 0.5f -> Color(0xFF4CAF50)
        progress < 0.8f -> Color(0xFFFF9800)
        else -> Color(0xFFF44336)
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {

            Text("Credit Used: Rs. $used / Rs. $limit")

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = progress,
                color = color,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                "Remaining Credit: Rs. ${limit - used}",
                color = color,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

/* ---------------- AI INSIGHT ---------------- */

@Composable
fun InsightCardModern(text: String) {

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.AutoGraph, null, tint = Color(0xFF0D47A1))
            Spacer(modifier = Modifier.width(12.dp))
            Text(text)
        }
    }
}

/* ---------------- QUICK ACTION ---------------- */

@Composable
fun DashboardAction(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = Color(0xFF0D47A1).copy(alpha = 0.12f),
            modifier = Modifier.size(64.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Color(0xFF0D47A1))
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(title)
    }
}

/* ---------------- SECTION TITLE ---------------- */

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
}