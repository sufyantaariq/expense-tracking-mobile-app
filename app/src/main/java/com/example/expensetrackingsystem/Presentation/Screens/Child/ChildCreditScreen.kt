package com.example.expensetrackingsystem.Presentation.Screens.Child

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChildCreditScreen() {

    val limit = 3000
    val used = 2100

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("My Credit") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Card(shape = RoundedCornerShape(14.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text("Credit Limit: Rs. $limit")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Used: Rs. $used")
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        "Remaining: Rs. ${limit - used}",
                        color = Color(0xFF4CAF50)
                    )
                }
            }
        }
    }
}