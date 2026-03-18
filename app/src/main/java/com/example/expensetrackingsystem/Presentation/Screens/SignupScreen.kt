package com.example.expensetrackingsystem.Presentation.Screens

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetrackingsystem.Presentation.viewmodel.SignupViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignupScreen(
    onSignupClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    val viewModel: SignupViewModel =
        androidx.lifecycle.viewmodel.compose.viewModel()
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    var nameError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }
    var confirmPasswordError by remember { mutableStateOf(false) }
    var role by remember { mutableStateOf("user") }
    var expanded by remember { mutableStateOf(false) }

    val roles = listOf("user", "parent", "child")
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.85f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Create Account",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Sign up to get started",
                color = Color.Gray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            // ---------- NAME ----------
            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    nameError = false
                },
                label = { Text("Full Name") },
                singleLine = true,
                isError = nameError,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            if (nameError) {
                ErrorText("Name is required")
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ---------- EMAIL ----------
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = false
                },
                label = { Text("Email") },
                singleLine = true,
                isError = emailError,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            if (emailError) {
                val errorText =
                    if (email.isBlank()) "Email is required"
                    else "Enter a valid email address"

                ErrorText(errorText)
            }

            Spacer(modifier = Modifier.height(14.dp))

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {

                OutlinedTextField(
                    value = role,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Role") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {

                    roles.forEach {

                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                role = it
                                expanded = false
                            }
                        )

                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ---------- PASSWORD ----------
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = false
                },
                label = { Text("Password") },
                singleLine = true,
                isError = passwordError,
                visualTransformation =
                    if (passwordVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector =
                                if (passwordVisible)
                                    Icons.Default.Visibility
                                else
                                    Icons.Default.VisibilityOff,
                            contentDescription = "Toggle password"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            if (passwordError) {
                ErrorText("Password is required")
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ---------- CONFIRM PASSWORD ----------
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    confirmPasswordError = false
                },
                label = { Text("Confirm Password") },
                singleLine = true,
                isError = confirmPasswordError,
                visualTransformation =
                    if (confirmPasswordVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(
                            imageVector =
                                if (confirmPasswordVisible)
                                    Icons.Default.Visibility
                                else
                                    Icons.Default.VisibilityOff,
                            contentDescription = "Toggle confirm password"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            if (confirmPasswordError) {
                ErrorText("Passwords do not match")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ---------- SIGN UP BUTTON ----------
            Button(
                onClick = {

                    val isNameValid = name.isNotBlank()
                    val isEmailFilled = email.isNotBlank()
                    val isEmailFormatValid = isValidEmail(email)
                    val isPasswordValid = password.isNotBlank()
                    val doPasswordsMatch = password == confirmPassword

                    nameError = !isNameValid
                    emailError = !isEmailFilled || !isEmailFormatValid
                    passwordError = !isPasswordValid
                    confirmPasswordError = !doPasswordsMatch

                    if (
                        isNameValid &&
                        isEmailFilled &&
                        isEmailFormatValid &&
                        isPasswordValid &&
                        doPasswordsMatch
                    ) {

                        viewModel.register(
                            name,
                            email,
                            password,
                            role
                        )

                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1877F2)
                )
            ) {
                Text("Sign Up", fontSize = 16.sp, color = Color.White)
            }
            if (viewModel.signupSuccess.value) {
                onSignupClick()
            }

            if (viewModel.errorMessage.value.isNotEmpty()) {
                Text(
                    text = viewModel.errorMessage.value,
                    color = Color.Red
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ---------- LOGIN LINK ----------
            Row {
                Text("Already have an account? ")
                Text(
                    text = "Login",
                    color = Color(0xFF1877F2),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        onLoginClick()
                    }
                )
            }
        }
    }
}

@Composable
private fun ErrorText(text: String) {
    Text(
        text = text,
        color = Color.Red,
        fontSize = 12.sp,
    )
}

// ---------- EMAIL VALIDATION ----------
private fun isValidEmail(email: String): Boolean {
    return Patterns.EMAIL_ADDRESS.matcher(email).matches()
}
