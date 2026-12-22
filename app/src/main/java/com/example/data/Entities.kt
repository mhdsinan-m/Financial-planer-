package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val amount: Double,
    val type: String, // "INCOME", "EXPENSE", "TRANSFER"
    val category: String,
    val paymentMethod: String, // "Cash", "UPI", "Bank Transfer", "Debit Card", "Credit Card"
    val date: Long, // timestamp
    val notes: String = ""
)

@Entity(tableName = "financial_goals")
data class FinancialGoalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val name: String,
    val targetAmount: Double,
    val currentAmount: Double,
    val targetDate: Long,
    val priority: String, // "High", "Medium", "Low"
    val description: String = ""
)

@Entity(tableName = "loans_emi")
data class LoanEmiEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val loanName: String,
    val loanAmount: Double,
    val interestRate: Double,
    val durationMonths: Int,
    val monthlyEmi: Double,
    val emiDayOfMonth: Int, // e.g. 5th of every month
    val remainingBalance: Double,
    val startDate: Long,
    val endDate: Long,
    val status: String = "ACTIVE" // "ACTIVE", "COMPLETED"
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val amount: Double,
    val dueDate: Long,
    val type: String, // "EMI", "BILL", "SUBSCRIPTION", "CUSTOM"
    val isPaid: Boolean = false,
    val notes: String = ""
)

@Entity(tableName = "budget_settings")
data class BudgetSettingEntity(
    @PrimaryKey val id: Int = 1,
    val monthlyIncome: Double = 30000.0,
    val fixedExpenses: Double = 8000.0,
    val monthlyEmi: Double = 4000.0,
    val savingsTarget: Double = 5000.0,
    val otherCommitments: Double = 0.0,
    val monthlyBudgetLimit: Double = 25000.0,
    val currencySymbol: String = "₹",
    val isDarkMode: Boolean = false,
    val appPin: String = ""
)
