package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.LocalDate

data class ExpenseModel(
    val id: Int,
    val title: String,
    val category: String,
    val amount: Int,
    val date: LocalDate
)

enum class DateFilter { WEEK, MONTH, ALL }
enum class SortOption { AMOUNT_HIGH, AMOUNT_LOW, DATE_NEW, DATE_OLD }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedExpenseScreen() {

    var searchQuery by remember { mutableStateOf("") }
    var selectedDateFilter by remember { mutableStateOf(DateFilter.ALL) }
    var selectedSort by remember { mutableStateOf(SortOption.DATE_NEW) }

    var expenses by remember {
        mutableStateOf(
            listOf(
                ExpenseModel(1, "KFC Dinner", "Food", 500, LocalDate.now()),
                ExpenseModel(2, "Bus Ticket", "Transport", 300, LocalDate.now().minusDays(2)),
                ExpenseModel(3, "Clothes", "Shopping", 1200, LocalDate.now().minusDays(5)),
                ExpenseModel(4, "Snacks", "Food", 150, LocalDate.now().minusDays(10))
            )
        )
    }

    val filteredList = expenses
        .filter { it.title.contains(searchQuery, true) }
        .filter {
            when (selectedDateFilter) {
                DateFilter.WEEK -> it.date.isAfter(LocalDate.now().minusDays(7))
                DateFilter.MONTH -> it.date.isAfter(LocalDate.now().minusDays(30))
                DateFilter.ALL -> true
            }
        }
        .sortedWith(
            when (selectedSort) {
                SortOption.AMOUNT_HIGH -> compareByDescending { it.amount }
                SortOption.AMOUNT_LOW -> compareBy { it.amount }
                SortOption.DATE_NEW -> compareByDescending { it.date }
                SortOption.DATE_OLD -> compareBy { it.date }
            }
        )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expense Manager") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            /* SEARCH */

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Search, null) },
                placeholder = { Text("Search expenses...") },
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            /* DATE FILTER */

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DateFilter.values().forEach {
                    FilterChip(
                        selected = selectedDateFilter == it,
                        onClick = { selectedDateFilter = it },
                        label = { Text(it.name) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            /* SORT */

            var expanded by remember { mutableStateOf(false) }

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedSort.name,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Sort By") },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    SortOption.values().forEach {
                        DropdownMenuItem(
                            text = { Text(it.name) },
                            onClick = {
                                selectedSort = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            /* LIST */

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = filteredList,
                    key = { it.id }
                ) { expense ->

                    val dismissState = rememberSwipeToDismissBoxState(
                        confirmValueChange = {
                            if (it == SwipeToDismissBoxValue.EndToStart) {
                                expenses = expenses.filter { e -> e.id != expense.id }
                            }
                            true
                        }
                    )

                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn(tween(300)) + slideInVertically(),
                        exit = fadeOut()
                    ) {

                        SwipeToDismissBox(
                            state = dismissState,
                            backgroundContent = {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color.Red.copy(alpha = 0.2f))
                                        .padding(16.dp),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = null,
                                        tint = Color.Red
                                    )
                                }
                            }
                        ) {
                            ExpenseCard(expense)
                        }
                    }
                }
            }
        }
    }
}

/* EXPENSE CARD */

@Composable
fun ExpenseCard(expense: ExpenseModel) {

    Card(
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .background(
                            Color(0xFFF44336).copy(alpha = 0.12f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        expense.title.first().toString(),
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF44336)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(expense.title, fontWeight = FontWeight.SemiBold)
                    Text(
                        "${expense.category} • ${expense.date}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }

            Text(
                "- Rs. ${expense.amount}",
                color = Color(0xFFF44336),
                fontWeight = FontWeight.Bold
            )
        }
    }
}