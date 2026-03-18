package com.example.expensetrackingsystem.Presentation.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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

data class ChildModel(
    val id: Int,
    val name: String,
    val email: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChildrenListScreen(

    onBack: () -> Unit = {},
    onAddChild: () -> Unit ,
    onChildClick: () -> Unit ,
    viewModel: ParentViewModel = viewModel()

) {

    val children = viewModel.children
    val isLoading by viewModel.isLoading

    LaunchedEffect(Unit) {
        viewModel.loadChildren()
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = { Text("My Children") },

                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },

                actions = {
                    IconButton(onClick = onAddChild) {
                        Icon(Icons.Default.Add, null)
                    }
                }

            )
        }

    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when {

                /* Loading State */

                isLoading -> {

                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )

                }

                /* Empty State */

                children.isEmpty() -> {

                    Column(
                        modifier = Modifier
                            .align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Icon(
                            Icons.Default.Group,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(60.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            "No Children Found",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "Tap + to add your first child",
                            color = Color.Gray
                        )
                    }
                }

                /* Data Loaded */

                else -> {

                    LazyColumn(

                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 10.dp),

                        verticalArrangement = Arrangement.spacedBy(12.dp)

                    ) {

                        items(children) { child ->

                            ChildListCard(child = child) {
                                viewModel.selectChild(
                                    name = child.name,
                                    id = child.id
                                )
                                onChildClick()
                            }

                        }

                    }
                }
            }
        }
    }
}

@Composable
fun ChildListCard(

    child: ChildModel,
    onClick: () -> Unit

) {

    Card(

        shape = RoundedCornerShape(18.dp),

        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },

        elevation = CardDefaults.cardElevation(4.dp)

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically,

            horizontalArrangement = Arrangement.SpaceBetween

        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                Box(

                    modifier = Modifier
                        .size(50.dp)
                        .background(
                            Color(0xFF2E7D32).copy(alpha = 0.15f),
                            CircleShape
                        ),

                    contentAlignment = Alignment.Center

                ) {

                    Text(

                        child.name.first().toString(),

                        fontWeight = FontWeight.Bold,

                        color = Color(0xFF2E7D32)

                    )

                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {

                    Text(

                        child.name,

                        fontWeight = FontWeight.Bold,

                        style = MaterialTheme.typography.titleMedium

                    )

                    Text(

                        child.email,

                        color = Color.Gray,

                        style = MaterialTheme.typography.bodySmall

                    )

                }

            }

            Icon(Icons.Default.ArrowForward, null)

        }

    }

}
