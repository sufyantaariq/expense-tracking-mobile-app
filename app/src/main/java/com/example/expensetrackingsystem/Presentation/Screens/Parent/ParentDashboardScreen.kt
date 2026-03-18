package com.example.expensetrackingsystem.Presentation.Screens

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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetrackingsystem.Presentation.viewmodel.ParentViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentDashboardScreen(
    viewModel: ParentViewModel = viewModel(),
    onLogout:()-> Unit,
    navigateToChildrenScreen:()-> Unit,
    navigateToAssignBudgetScreen:()->Unit,
    navigateToCreditMS :()->Unit
) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val children by viewModel.childrenCount
    val assignedBudget by viewModel.totalBudget
    val spent by viewModel.totalSpent
    val credit by viewModel.totalCredit
//    val alerts by viewModel.alerts

    LaunchedEffect(Unit) {
        viewModel.loadDashboard()
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {

            ModalDrawerSheet {

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "Parent Panel",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                HorizontalDivider()

                DrawerItem("Dashboard", Icons.Default.Home)
                DrawerItem("Children", Icons.Default.Group, onClick = {navigateToChildrenScreen()})
                DrawerItem("Assign Budget", Icons.Default.AttachMoney, onClick = {navigateToAssignBudgetScreen()})
                DrawerItem("Reports", Icons.Default.Assessment)
                DrawerItem("Credit Management", Icons.Default.CreditCard, onClick = {navigateToCreditMS()})
                DrawerItem("Alerts", Icons.Default.Warning)
                DrawerItem("Profile", Icons.Default.Person)
                DrawerItem("Logout", Icons.Default.ExitToApp, onClick = {onLogout()})

            }
        }
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Parent Dashboard") },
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

                /* HEADER */

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF2E7D32)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        Text(
                            "Family Overview",
                            color = Color.White.copy(alpha = 0.8f)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            "$children Children Linked",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Financial Summary")

                ParentSummaryCard(
                    "Total Assigned Budget",
                    "Rs. $assignedBudget",
                    Color(0xFF1976D2)
                )

                ParentSummaryCard(
                    "Total Spent",
                    "Rs. $spent",
                    Color(0xFFF44336)
                )

                ParentSummaryCard(
                    "Total Credit Used",
                    "Rs. $credit",
                    Color(0xFFFF9800)
                )

                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Recent Alerts")


                    AlertCard(message = "")


                Spacer(modifier = Modifier.height(24.dp))

                SectionTitle("Quick Actions")

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    ParentActionButton("Children", Icons.Default.Group, onClick = {navigateToChildrenScreen()})
                    ParentActionButton("Assign Budget", Icons.Default.AttachMoney, onClick = {navigateToAssignBudgetScreen()})
                    ParentActionButton("Reports", Icons.Default.Assessment)

                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun DrawerItem(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick:()->Unit={}) {
    NavigationDrawerItem(
        label = { Text(title) },
        selected = false,
        onClick = { onClick()},
        icon = { Icon(icon, null) }
    )
}


/* SUMMARY CARD */

@Composable
fun ParentSummaryCard(title: String, value: String, color: Color) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()

            .padding(top = 12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title)
            Text(value, fontWeight = FontWeight.Bold, color = color)
        }
    }
}

/* ACTION BUTTON */

@Composable
fun ParentActionButton(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit={}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { }
    ) {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color(0xFF2E7D32).copy(alpha = 0.15f),
            modifier = Modifier.size(60.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                IconButton(onClick={
                    onClick()
                }) {
                    Icon(icon, null, tint = Color(0xFF2E7D32))

                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(title)
    }
}

/* ALERT CARD */

@Composable
fun AlertCard(message: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFEBEE)
        )
    ) {

        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(Icons.Default.Warning, null, tint = Color.Red)

            Spacer(modifier = Modifier.width(10.dp))

            Text(message)

        }
    }
}
