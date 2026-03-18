package com.example.expensetrackingsystem.Presentation.Screens.Child

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class GoalModel(
    val title: String,
    val targetAmount: Int,
    val savedAmount: Int,
    val deadline: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChildGoalScreen() {

    val goals = listOf(
        GoalModel("New Bicycle", 15000, 9000, "30 Apr 2024"),
        GoalModel("Gaming Console", 40000, 12000, "15 Jun 2024"),
        GoalModel("School Trip", 8000, 6000, "10 Mar 2024")
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("My Goals") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                "Savings Goals",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn {
                items(goals) { goal ->
                    GoalItem(goal)
                }
            }
        }
    }
}

@Composable
fun GoalItem(goal: GoalModel) {

    val progress = goal.savedAmount.toFloat() / goal.targetAmount
    val remaining = goal.targetAmount - goal.savedAmount

    val statusColor =
        if (progress >= 0.75f) Color(0xFF4CAF50)
        else if (progress >= 0.4f) Color(0xFFFF9800)
        else Color(0xFFF44336)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            statusColor.copy(alpha = 0.15f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Flag,
                        contentDescription = null,
                        tint = statusColor
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        goal.title,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Deadline: ${goal.deadline}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text("Saved: Rs. ${goal.savedAmount} / Rs. ${goal.targetAmount}")

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth(),
                color = statusColor
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                "Remaining: Rs. $remaining",
                color = statusColor,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}