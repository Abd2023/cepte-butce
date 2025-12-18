package com.example.ceptebutce.data.repository

import com.example.ceptebutce.data.local.ExpenseDao
import com.example.ceptebutce.data.local.ExpenseEntity
import com.example.ceptebutce.data.remote.CurrencyApi
import kotlinx.coroutines.flow.Flow

class ExpenseRepository(
    private val expenseDao: ExpenseDao,
    private val currencyApi: CurrencyApi
) {
    val allExpenses: Flow<List<ExpenseEntity>> = expenseDao.getAllExpenses()
    val totalExpense: Flow<Double?> = expenseDao.getTotalExpense()
    val totalIncome: Flow<Double?> = expenseDao.getTotalIncome()

    suspend fun addExpense(expense: ExpenseEntity) {
        expenseDao.insertExpense(expense)
    }

    suspend fun getUsdRate(): Double {
        return try {
            val response = currencyApi.getRates()
            response.rates["TRY"] ?: 0.0
        } catch (e: Exception) {
            -1.0 // Error case
        }
    }
}
