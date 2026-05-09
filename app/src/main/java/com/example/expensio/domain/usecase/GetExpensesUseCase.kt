package com.example.expensio.domain.usecase

import com.example.expensio.domain.model.Expense
import com.example.expensio.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetExpensesUseCase @Inject constructor(private val repository: ExpenseRepository) {

    operator fun invoke(): Flow<List<Expense>> {
        return repository.getExpenses()
    }
}