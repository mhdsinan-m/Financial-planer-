package com.example.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.DailyFinanceTheme
import com.example.viewmodel.FinanceViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyFinanceTheme {
                val viewModel: FinanceViewModel = viewModel()
                var currentTab by remember { mutableStateOf("dashboard") }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentTab == "dashboard",
                                onClick = { currentTab = "dashboard" },
                                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                label = { Text("Home") }
                            )
                            NavigationBarItem(
                                selected = currentTab == "transactions",
                                onClick = { currentTab = "transactions" },
                                icon = { Icon(Icons.Default.Receipt, contentDescription = "Transactions") },
                                label = { Text("Transactions") }
                            )
                            NavigationBarItem(
                                selected = currentTab == "budget",
                                onClick = { currentTab = "budget" },
                                icon = { Icon(Icons.Default.Calculate, contentDescription = "Budget") },
                                label = { Text("Budget") }
                            )
                            NavigationBarItem(
                                selected = currentTab == "goals",
                                onClick = { currentTab = "goals" },
                                icon = { Icon(Icons.Default.Savings, contentDescription = "Goals") },
                                label = { Text("Goals") }
                            )
                            NavigationBarItem(
                                selected = currentTab == "more",
                                onClick = { currentTab = "more" },
                                icon = { Icon(Icons.Default.Menu, contentDescription = "More") },
                                label = { Text("More") }
                            )
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        when (currentTab) {
                            "dashboard" -> DashboardScreen(
                                viewModel = viewModel,
                                onNavigateTransactions = { currentTab = "transactions" },
                                onNavigateBudget = { currentTab = "budget" },
                                onNavigateGoals = { currentTab = "goals" },
                                onNavigateEmis = { currentTab = "emis" }
                            )
                            "transactions" -> TransactionsScreen(viewModel = viewModel)
                            "budget" -> BudgetCalculatorScreen(viewModel = viewModel)
                            "goals" -> GoalsScreen(viewModel = viewModel)
                            "emis" -> EmiLoansScreen(viewModel = viewModel)
                            "calendar" -> CalendarScreen(viewModel = viewModel)
                            "reports" -> ReportsScreen(viewModel = viewModel)
                            "settings" -> SettingsScreen(viewModel = viewModel)
                            "more" -> MoreMenuScreen(
                                onNavigateEmis = { currentTab = "emis" },
                                onNavigateCalendar = { currentTab = "calendar" },
                                onNavigateReports = { currentTab = "reports" },
                                onNavigateSettings = { currentTab = "settings" }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MoreMenuScreen(
    onNavigateEmis: () -> Unit,
    onNavigateCalendar: () -> Unit,
    onNavigateReports: () -> Unit,
    onNavigateSettings: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "More Financial Tools", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ElevatedCard(onClick = onNavigateEmis, modifier = Modifier.fillMaxWidth()) {
                ListItem(
                    headlineContent = { Text("EMI & Loan Management") },
                    leadingContent = { Icon(Icons.Default.ReceiptLong, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                )
            }
            ElevatedCard(onClick = onNavigateCalendar, modifier = Modifier.fillMaxWidth()) {
                ListItem(
                    headlineContent = { Text("Calendar & Reminders") },
                    leadingContent = { Icon(Icons.Default.Event, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                )
            }
            ElevatedCard(onClick = onNavigateReports, modifier = Modifier.fillMaxWidth()) {
                ListItem(
                    headlineContent = { Text("Reports & Analytics") },
                    leadingContent = { Icon(Icons.Default.BarChart, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                )
            }
            ElevatedCard(onClick = onNavigateSettings, modifier = Modifier.fillMaxWidth()) {
                ListItem(
                    headlineContent = { Text("Settings & Data Management") },
                    leadingContent = { Icon(Icons.Default.Settings, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                )
            }
        }
    }
}
