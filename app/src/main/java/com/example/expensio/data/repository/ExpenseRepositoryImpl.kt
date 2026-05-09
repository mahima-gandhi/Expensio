package com.example.expensio.data.repository

import com.example.expensio.data.local.ExpenseDao
import com.example.expensio.data.mapper.toDomain
import com.example.expensio.data.mapper.toEntity
import com.example.expensio.domain.model.Expense
import com.example.expensio.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(private val dao: ExpenseDao) : ExpenseRepository {
    override fun getExpenses(): Flow<List<Expense>> {
        return dao.getExpense().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun addExpense(expense: Expense) {
        dao.insertExpense(expense.toEntity())

    }

    override suspend fun deleteExpense(expense: Expense) {
        dao.deleteExpense(expense.toEntity())
    }

    override suspend fun updateExpense(expense: Expense) {
        dao.updateExpense(expense.toEntity())
    }
}