package com.example.expensio.domain.repository

import com.example.expensio.domain.model.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {

     fun getExpenses(): Flow<List<Expense>>

    suspend fun addExpense(expense: Expense)

    suspend fun deleteExpense(expense: Expense)

    suspend fun updateExpense(expense: Expense)
}