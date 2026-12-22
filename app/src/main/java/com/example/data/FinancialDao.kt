package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FinancialDao {

    // Transactions
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<TransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)

    @Update
    suspend fun updateTransaction(transaction: TransactionEntity)

    @Delete
    suspend fun deleteTransaction(transaction: TransactionEntity)

    @Query("DELETE FROM transactions")
    suspend fun deleteAllTransactions()

    // Financial Goals
    @Query("SELECT * FROM financial_goals ORDER BY targetDate ASC")
    fun getAllGoals(): Flow<List<FinancialGoalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: FinancialGoalEntity)

    @Update
    suspend fun updateGoal(goal: FinancialGoalEntity)

    @Delete
    suspend fun deleteGoal(goal: FinancialGoalEntity)

    // Loans & EMIs
    @Query("SELECT * FROM loans_emi ORDER BY emiDayOfMonth ASC")
    fun getAllLoans(): Flow<List<LoanEmiEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLoan(loan: LoanEmiEntity)

    @Update
    suspend fun updateLoan(loan: LoanEmiEntity)

    @Delete
    suspend fun deleteLoan(loan: LoanEmiEntity)

    // Reminders
    @Query("SELECT * FROM reminders ORDER BY dueDate ASC")
    fun getAllReminders(): Flow<List<ReminderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: ReminderEntity)

    @Update
    suspend fun updateReminder(reminder: ReminderEntity)

    @Delete
    suspend fun deleteReminder(reminder: ReminderEntity)

    // Budget Settings
    @Query("SELECT * FROM budget_settings WHERE id = 1")
    fun getBudgetSetting(): Flow<BudgetSettingEntity?>

    @Query("SELECT * FROM budget_settings WHERE id = 1")
    suspend fun getBudgetSettingSync(): BudgetSettingEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateBudgetSetting(setting: BudgetSettingEntity)
}
