package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BudgetSettingEntity
import com.example.viewmodel.FinanceViewModel
import java.text.NumberFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetCalculatorScreen(viewModel: FinanceViewModel) {
    val budgetSetting by viewModel.budgetSetting.collectAsState()
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("en", "IN"))

    var incomeInput by remember(budgetSetting) { mutableStateOf(budgetSetting.monthlyIncome.toString()) }
    var fixedInput by remember(budgetSetting) { mutableStateOf(budgetSetting.fixedExpenses.toString()) }
    var emiInput by remember(budgetSetting) { mutableStateOf(budgetSetting.monthlyEmi.toString()) }
    var savingsInput by remember(budgetSetting) { mutableStateOf(budgetSetting.savingsTarget.toString()) }
    var otherInput by remember(budgetSetting) { mutableStateOf(budgetSetting.otherCommitments.toString()) }

    val income = incomeInput.toDoubleOrNull() ?: 0.0
    val fixed = fixedInput.toDoubleOrNull() ?: 0.0
    val emi = emiInput.toDoubleOrNull() ?: 0.0
    val savings = savingsInput.toDoubleOrNull() ?: 0.0
    val other = otherInput.toDoubleOrNull() ?: 0.0

    val availableSpending = income - fixed - emi - savings - other
    val daysInMonth = 30
    val dailyLimit = (availableSpending / daysInMonth).coerceAtLeast(0.0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daily Budget Calculator", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Result Summary Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Calculated Daily Spending Limit",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = currencyFormat.format(dailyLimit),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Divider(color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.2f))
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = "Net Monthly Available", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
                            Text(text = currencyFormat.format(availableSpending), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(text = "Remaining Days", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f))
                            Text(text = "$daysInMonth Days", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Input Fields Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Monthly Financial Parameters",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = incomeInput,
                        onValueChange = { incomeInput = it },
                        label = { Text("Total Monthly Income (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = fixedInput,
                        onValueChange = { fixedInput = it },
                        label = { Text("Fixed Monthly Expenses (Rent, Bills) (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = emiInput,
                        onValueChange = { emiInput = it },
                        label = { Text("Total EMI & Loan Payments (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = savingsInput,
                        onValueChange = { savingsInput = it },
                        label = { Text("Savings Target (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = otherInput,
                        onValueChange = { otherInput = it },
                        label = { Text("Other Financial Commitments (₹)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            viewModel.updateBudgetSettings(
                                budgetSetting.copy(
                                    monthlyIncome = incomeInput.toDoubleOrNull() ?: 0.0,
                                    fixedExpenses = fixedInput.toDoubleOrNull() ?: 0.0,
                                    monthlyEmi = emiInput.toDoubleOrNull() ?: 0.0,
                                    savingsTarget = savingsInput.toDoubleOrNull() ?: 0.0,
                                    otherCommitments = otherInput.toDoubleOrNull() ?: 0.0,
                                    monthlyBudgetLimit = availableSpending
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Save & Recalculate Budget")
                    }
                }
            }
        }
    }
}
