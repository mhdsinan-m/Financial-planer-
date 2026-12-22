package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*

class FinanceViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).financialDao()

    val transactions: StateFlow<List<TransactionEntity>> = dao.getAllTransactions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val goals: StateFlow<List<FinancialGoalEntity>> = dao.getAllGoals()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val loans: StateFlow<List<LoanEmiEntity>> = dao.getAllLoans()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val reminders: StateFlow<List<ReminderEntity>> = dao.getAllReminders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _budgetSetting = MutableStateFlow(BudgetSettingEntity())
    val budgetSetting: StateFlow<BudgetSettingEntity> = _budgetSetting.asStateFlow()

    init {
        viewModelScope.launch {
            dao.getBudgetSetting().collect { setting ->
                if (setting != null) {
                    _budgetSetting.value = setting
                } else {
                    // Initialize default budget setting
                    val defaultSetting = BudgetSettingEntity()
                    dao.insertOrUpdateBudgetSetting(defaultSetting)
                    _budgetSetting.value = defaultSetting
                }
            }
        }
    }

    fun updateBudgetSettings(setting: BudgetSettingEntity) {
        viewModelScope.launch {
            dao.insertOrUpdateBudgetSetting(setting)
        }
    }

    fun addTransaction(title: String, amount: Double, type: String, category: String, paymentMethod: String, notes: String) {
        viewModelScope.launch {
            dao.insertTransaction(
                TransactionEntity(
                    title = title,
                    amount = amount,
                    type = type,
                    category = category,
                    paymentMethod = paymentMethod,
                    date = System.currentTimeMillis(),
                    notes = notes
                )
            )
        }
    }

    fun deleteTransaction(transaction: TransactionEntity) {
        viewModelScope.launch {
            dao.deleteTransaction(transaction)
        }
    }

    fun addGoal(name: String, targetAmount: Double, currentAmount: Double, targetDate: Long, priority: String, description: String) {
        viewModelScope.launch {
            dao.insertGoal(
                FinancialGoalEntity(
                    name = name,
                    targetAmount = targetAmount,
                    currentAmount = currentAmount,
                    targetDate = targetDate,
                    priority = priority,
                    description = description
                )
            )
        }
    }

    fun updateGoalProgress(goal: FinancialGoalEntity, newCurrentAmount: Double) {
        viewModelScope.launch {
            dao.updateGoal(goal.copy(currentAmount = newCurrentAmount))
        }
    }

    fun deleteGoal(goal: FinancialGoalEntity) {
        viewModelScope.launch {
            dao.deleteGoal(goal)
        }
    }

    fun addLoan(
        loanName: String,
        loanAmount: Double,
        interestRate: Double,
        durationMonths: Int,
        monthlyEmi: Double,
        emiDayOfMonth: Int,
        remainingBalance: Double,
        startDate: Long,
        endDate: Long
    ) {
        viewModelScope.launch {
            dao.insertLoan(
                LoanEmiEntity(
                    loanName = loanName,
                    loanAmount = loanAmount,
                    interestRate = interestRate,
                    durationMonths = durationMonths,
                    monthlyEmi = monthlyEmi,
                    emiDayOfMonth = emiDayOfMonth,
                    remainingBalance = remainingBalance,
                    startDate = startDate,
                    endDate = endDate
                )
            )
        }
    }

    fun deleteLoan(loan: LoanEmiEntity) {
        viewModelScope.launch {
            dao.deleteLoan(loan)
        }
    }

    fun addReminder(title: String, amount: Double, dueDate: Long, type: String, notes: String) {
        viewModelScope.launch {
            dao.insertReminder(
                ReminderEntity(
                    title = title,
                    amount = amount,
                    dueDate = dueDate,
                    type = type,
                    notes = notes
                )
            )
        }
    }

    fun toggleReminderPaid(reminder: ReminderEntity) {
        viewModelScope.launch {
            dao.updateReminder(reminder.copy(isPaid = !reminder.isPaid))
        }
    }

    fun deleteReminder(reminder: ReminderEntity) {
        viewModelScope.launch {
            dao.deleteReminder(reminder)
        }
    }

    fun seedSampleData() {
        viewModelScope.launch {
            // Seed sample budget settings
            dao.insertOrUpdateBudgetSetting(
                BudgetSettingEntity(
                    monthlyIncome = 45000.0,
                    fixedExpenses = 12000.0,
                    monthlyEmi = 6500.0,
                    savingsTarget = 10000.0,
                    otherCommitments = 2000.0,
                    monthlyBudgetLimit = 35000.0
                )
            )
            // Seed transactions
            val now = System.currentTimeMillis()
            val dayMillis = 24 * 60 * 60 * 1000L
            dao.insertTransaction(TransactionEntity(title = "Monthly Salary", amount = 45000.0, type = "INCOME", category = "Salary", paymentMethod = "Bank Transfer", date = now - 5 * dayMillis, notes = "December Salary"))
            dao.insertTransaction(TransactionEntity(title = "Grocery Supermarket", amount = 2450.0, type = "EXPENSE", category = "Food", paymentMethod = "UPI", date = now - dayMillis, notes = "Weekly groceries"))
            dao.insertTransaction(TransactionEntity(title = "Electricity Bill", amount = 1850.0, type = "EXPENSE", category = "Electricity", paymentMethod = "UPI", date = now - 2 * dayMillis, notes = "Home power bill"))
            dao.insertTransaction(TransactionEntity(title = "Uber Ride", amount = 350.0, type = "EXPENSE", category = "Transportation", paymentMethod = "UPI", date = now))
            dao.insertTransaction(TransactionEntity(title = "Restaurant Dinner", amount = 1200.0, type = "EXPENSE", category = "Food", paymentMethod = "Credit Card", date = now))

            // Seed goals
            dao.insertGoal(FinancialGoalEntity(name = "Emergency Fund", targetAmount = 100000.0, currentAmount = 45000.0, targetDate = now + 90 * dayMillis, priority = "High", description = "6 months living expenses"))
            dao.insertGoal(FinancialGoalEntity(name = "New Laptop", targetAmount = 75000.0, currentAmount = 30000.0, targetDate = now + 60 * dayMillis, priority = "Medium", description = "MacBook Air M3"))

            // Seed loans / EMI
            dao.insertLoan(LoanEmiEntity(loanName = "Home Loan", loanAmount = 2500000.0, interestRate = 8.5, durationMonths = 240, monthlyEmi = 21700.0, emiDayOfMonth = 10, remainingBalance = 2350000.0, startDate = now - 180 * dayMillis, endDate = now + 7200 * dayMillis))
        }
    }

    fun resetAllData() {
        viewModelScope.launch {
            dao.deleteAllTransactions()
            dao.insertOrUpdateBudgetSetting(BudgetSettingEntity())
        }
    }
}
