package com.example.expensio.domain.usecase

import com.example.expensio.domain.model.Expense
import com.example.expensio.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateExpenseUseCase @Inject constructor(private val repository: ExpenseRepository) {

   suspend operator fun invoke(expense: Expense){
        return repository.updateExpense(expense)
    }
}