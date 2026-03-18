package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentReportsScreen() {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Parent Reports") }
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

            /* OVERVIEW */

            SectionTitle("Overall Summary")

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                ReportSummaryCard("Total Spent", "Rs. 7,700", Color(0xFFF44336))
                ReportSummaryCard("Total Budget", "Rs. 9,000", Color(0xFF1976D2))
            }

            /* CHILD SPENDING */

            SectionTitle("Spending by Child")

            ChildReportCard("Ali Jr", 3200, 5000)
            ChildReportCard("Sara Jr", 4500, 4000)

            /* CATEGORY BREAKDOWN */

            SectionTitle("Category Breakdown")

            CategoryReportItem("Food", 3000)
            CategoryReportItem("Transport", 800)
            CategoryReportItem("Shopping", 1200)

            /* MONTHLY COMPARISON */

            SectionTitle("Monthly Comparison")

            ComparisonCard(
                currentMonth = 7700,
                previousMonth = 6500
            )

            /* AI INSIGHTS */

            SectionTitle("AI Insights")

            AIInsightCard("Sara Jr exceeded shopping budget by 12%.")
            AIInsightCard("Family spending increased 18% compared to last month.")

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

/* SUMMARY CARD */

@Composable
fun ReportSummaryCard(
    title: String,
    value: String,
    color: Color
) {
    Card(
        shape = RoundedCornerShape(16.dp),
//        modifier = Modifier.weight(1f)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(title, color = Color.Gray)
            Spacer(modifier = Modifier.height(6.dp))
            Text(value, fontWeight = FontWeight.Bold, color = color)
        }
    }
}

/* CHILD REPORT CARD */

@Composable
fun ChildReportCard(
    childName: String,
    spent: Int,
    budget: Int
) {
    val progress = spent.toFloat() / budget

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(childName, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(6.dp))

            Text("Rs. $spent / Rs. $budget")

            Spacer(modifier = Modifier.height(6.dp))

            LinearProgressIndicator(
                progress = progress.coerceAtMost(1f),
                modifier = Modifier.fillMaxWidth(),
                color = if (spent > budget) Color.Red else Color(0xFF4CAF50)
            )
        }
    }
}

/* CATEGORY ITEM */

@Composable
fun CategoryReportItem(
    category: String,
    amount: Int
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(category)
            Text("Rs. $amount", fontWeight = FontWeight.Bold)
        }
    }
}

/* MONTHLY COMPARISON */

@Composable
fun ComparisonCard(
    currentMonth: Int,
    previousMonth: Int
) {
    val difference = currentMonth - previousMonth
    val increased = difference > 0

    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text("Current Month: Rs. $currentMonth")
            Text("Previous Month: Rs. $previousMonth")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                if (increased)
                    "Spending increased by Rs. $difference"
                else
                    "Spending decreased by Rs. ${-difference}",
                color = if (increased) Color.Red else Color(0xFF4CAF50),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/* AI INSIGHT */

@Composable
fun AIInsightCard(message: String) {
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

/* SECTION TITLE */


