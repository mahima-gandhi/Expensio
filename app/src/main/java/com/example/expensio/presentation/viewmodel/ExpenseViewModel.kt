package com.example.expensio.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensio.domain.usecase.AddEditExpenseUseCase
import com.example.expensio.domain.usecase.DeleteExpenseUseCase
import com.example.expensio.domain.model.Expense
import com.example.expensio.presentation.state.ExpenseState
import com.example.expensio.domain.usecase.GetExpensesUseCase
import com.example.expensio.domain.usecase.UpdateExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.launchIn

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val getExpenses: GetExpensesUseCase,
    private val addExpenseUseCase: AddEditExpenseUseCase,
    private val deleteExpenseUseCase: DeleteExpenseUseCase,
    private val updateExpenseUseCase: UpdateExpenseUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ExpenseState())
    val state: StateFlow<ExpenseState> = _state

    init {
        observeExpenses()
    }

    private fun observeExpenses() {
        getExpenses()
            .onStart {
                _state.value = _state.value.copy(isLoading = true)
            }
            .onEach { expenseList ->
                _state.value = ExpenseState(
                    expenses = expenseList,
                    isLoading = false
                )
            }
            .catch { e ->
                _state.value = ExpenseState(
                    error = e.message
                )
            }
            .launchIn(viewModelScope)
    }

    fun addExpense(expense: Expense) {
        viewModelScope.launch {
            addExpenseUseCase(expense)
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            deleteExpenseUseCase(expense)
        }
    }

    fun updateExpense(expense: Expense) {
        viewModelScope.launch {
            updateExpenseUseCase(expense)
        }
    }
}