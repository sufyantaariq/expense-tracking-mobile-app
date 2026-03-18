package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetrackingsystem.Presentation.viewmodel.ParentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssignBudgetScreen(
    onBack:()->Unit,
    viewModel: ParentViewModel = viewModel()
) {

    val children = viewModel.children
    val isLoading by viewModel.isLoading
    val message by viewModel.message

    var expanded by remember { mutableStateOf(false) }
    var selectedChildName by remember { mutableStateOf("") }
    var selectedChildId by remember { mutableStateOf<Int?>(null) }

    var totalBudget by remember { mutableStateOf("") }
    var selectedDuration by remember { mutableStateOf("Monthly") }

    val durations = listOf("Weekly", "Monthly")

    LaunchedEffect(Unit) {
        viewModel.loadChildren()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Assign Budget") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            /* CHILD DROPDOWN */

            Text("Select Child")

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {

                OutlinedTextField(
                    value = selectedChildName,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Choose Child") },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {

                    children.forEach { child ->

                        DropdownMenuItem(
                            text = { Text(child.name) },
                            onClick = {

                                selectedChildName = child.name
                                selectedChildId = child.id

                                expanded = false
                            }
                        )

                    }

                }

            }

            /* TOTAL BUDGET */

            OutlinedTextField(
                value = totalBudget,
                onValueChange = { totalBudget = it },
                label = { Text("Total Budget") },
                leadingIcon = { Icon(Icons.Default.AttachMoney, null) },
                modifier = Modifier.fillMaxWidth()
            )

            /* DURATION */

            Text("Budget Duration")

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {

                durations.forEach { duration ->

                    FilterChip(
                        selected = selectedDuration == duration,
                        onClick = { selectedDuration = duration },
                        label = { Text(duration) }
                    )

                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            /* SAVE BUTTON */

            Button(
                onClick = {

                    selectedChildId?.let {

                        viewModel.assignBudget(
                            childId = it,
                            totalBudget = totalBudget.toIntOrNull() ?: 0,
                            duration = selectedDuration
                        )

                    }

                },
                modifier = Modifier.fillMaxWidth()
            ) {

                if (isLoading)
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                else {
                    Icon(Icons.Default.Save, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Assign Budget")
                }

            }

            if (message.isNotEmpty()) {

                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error
                )

            }

        }

    }

}



