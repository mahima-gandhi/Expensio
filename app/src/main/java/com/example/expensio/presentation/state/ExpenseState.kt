package com.example.expensio.presentation.state

import com.example.expensio.domain.model.Expense

data class ExpenseState(
    val expenses: List<Expense> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
