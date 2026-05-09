package com.example.expensio.domain.usecase

import com.example.expensio.domain.model.Expense
import com.example.expensio.domain.repository.ExpenseRepository
import javax.inject.Inject

class AddEditExpenseUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    suspend operator fun invoke(expense: Expense) {
        repository.addExpense(expense)
    }
}