package com.example.expensetrackingsystem.Presentation.Screens.Parent


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetrackingsystem.Presentation.viewmodel.ParentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddChildScreen(

    onBack: () -> Unit = {},
    onSuccess: () -> Unit ,

    viewModel: ParentViewModel = viewModel()

) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading
    val message by viewModel.message

    Scaffold(

        topBar = {

            TopAppBar(

                title = { Text("Add Child") },

                navigationIcon = {

                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null)
                    }

                }

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            OutlinedTextField(

                value = name,
                onValueChange = { name = it },

                label = { Text("Child Name") },

                modifier = Modifier.fillMaxWidth()

            )

            OutlinedTextField(

                value = email,
                onValueChange = { email = it },

                label = { Text("Email") },

                modifier = Modifier.fillMaxWidth()

            )

            OutlinedTextField(

                value = password,
                onValueChange = { password = it },

                label = { Text("Password") },

                visualTransformation = PasswordVisualTransformation(),

                modifier = Modifier.fillMaxWidth()

            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(

                onClick = {

                    viewModel.createChild(
                        name = name,
                        email = email,
                        password = password,
                        onSuccess = onSuccess
                    )

                },

                modifier = Modifier.fillMaxWidth()

            ) {

                if (isLoading)
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                else
                    Text("Create Child")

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
