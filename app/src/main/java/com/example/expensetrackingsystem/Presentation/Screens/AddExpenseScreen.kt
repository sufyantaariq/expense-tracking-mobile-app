package com.example.expensetrackingsystem.Presentation.Screens


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetrackingsystem.Presentation.viewmodel.ChildViewModel
import com.vanpra.composematerialdialogs.MaterialDialog
import com.vanpra.composematerialdialogs.datetime.date.DatePickerDefaults
import com.vanpra.composematerialdialogs.datetime.date.datepicker
import com.vanpra.composematerialdialogs.rememberMaterialDialogState
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(
    onBackClick: () -> Unit,
    viewModel: ChildViewModel = viewModel()

) {
    var amount by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Food") }
    var note by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("Today") }
    var showDatePicker by remember { mutableStateOf(false) }
val isLoading  by viewModel.isLoading;
    val dateDialogState = rememberMaterialDialogState()
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val categories = listOf("Food", "Transport", "Shopping", "Bills", "Health", "Education", "Other")
    var expanded by remember { mutableStateOf(false) }
    // --- Date Picker Dialog
    LaunchedEffect(showDatePicker) {
        if (showDatePicker) {
            dateDialogState.show()
        }
    }
    MaterialDialog(
        dialogState = dateDialogState,
        backgroundColor = MaterialTheme.colorScheme.background,
        buttons = {
            positiveButton("OK") { showDatePicker = false }
            negativeButton("Cancel") { showDatePicker = false }
        },
        onCloseRequest = { showDatePicker = false }
    ) {
        datepicker(
            initialDate = try {
                LocalDate.parse(date, formatter)
            } catch (e: Exception) {
                LocalDate.now()
            },
            title = "Select Appointment Date",
            colors = DatePickerDefaults.colors(
                headerTextColor = MaterialTheme.colorScheme.onBackground,
                calendarHeaderTextColor = MaterialTheme.colorScheme.onBackground,
                dateActiveTextColor = MaterialTheme.colorScheme.background,
                dateInactiveTextColor = MaterialTheme.colorScheme.secondary
            )
        ) { pickedDate ->
            date = pickedDate.format(formatter)
            showDatePicker = false
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Expense") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // -------- Amount Card --------
            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.AttachMoney, contentDescription = null, tint = Color(0xFF1877F2))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Amount", fontWeight = FontWeight.SemiBold)

                    OutlinedTextField(
                        value = amount,
                        onValueChange = { newValue ->
                            // Allow only digits and one decimal point
                            if (newValue.matches(Regex("^\\d*(\\.\\d{0,2})?$"))) {
                                amount = newValue
                            }
                        },
                        placeholder = { Text("Enter amount") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // -------- Category Dropdown --------
            Text("Category", fontWeight = FontWeight.SemiBold)
            Box {
                OutlinedTextField(
                    value = category,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        IconButton(onClick = { expanded = true }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = null)
                        }
                    }
                )

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    categories.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                category = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // -------- Date --------
            Text("Date", fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = date,
                onValueChange = {},
                readOnly = true,
                label = { Text("Date ") },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Pick Date",
                        modifier = Modifier.clickable {
                            showDatePicker = true
                        }
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0XFF052A6C),
                    unfocusedBorderColor = Color.Gray,
                    disabledBorderColor = Color.LightGray,
                    errorBorderColor = Color.Magenta
                ),

                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // -------- Notes --------
            Text("Notes", fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                placeholder = { Text("Optional note") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            // -------- Save Button --------
            Button(
                onClick = {

                    viewModel.addExpense(
                        amount = amount.toDoubleOrNull() ?: 0.0,
                        category = category,
                        description = note,
                        transactionDate = date
                    )

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                if (isLoading) {

                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )

                } else {

                    Text(
                        "Save Expense",
                        fontSize = MaterialTheme.typography.titleMedium.fontSize
                    )

                }            }
        }
    }
}
