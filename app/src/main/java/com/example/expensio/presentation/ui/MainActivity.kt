package com.example.expensio.presentation.ui

import ExpenseScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.expensio.domain.model.Expense
import com.example.expensio.presentation.state.ExpenseState
import com.example.expensio.presentation.ui.compose.AddExpenseScreen
import com.example.expensio.presentation.ui.compose.HomeScreen
import com.example.expensio.presentation.ui.theme.ExpensioTheme
import com.example.expensio.presentation.viewmodel.ExpenseViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.runtime.collectAsState

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: ExpenseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExpensioTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    setNav(Modifier.padding(innerPadding))
                }
            }
        }
    }

    @Composable
    fun setNav(padding: Modifier) {

        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable("home") {
                HomeScreen(
                    viewModel,
                    padding,
                    navController,
                    onStartedClick = { navController.navigate("expense")
                    }
                )
            }

            composable("expense") {
                ExpenseScreen(
                    viewModel,
                    padding,
                    onAddClick = {
                        navController.navigate("addExpense")
                    },
                    onEditClick = { expense ->
                        navController.navigate(
                            "editExpense/${expense.id}"
                        )
                    }
                )
            }
            composable("addExpense") {
                AddExpenseScreen(
                    expense = null,
                    viewModel,
                    padding, onSave = {
                        navController.popBackStack()
                    }
                )
            }

            composable("editExpense/{id}") { backStackEntry ->

                val id = backStackEntry.arguments
                    ?.getString("id")
                    ?.toIntOrNull()

                val expense = viewModel.state.collectAsState().value.expenses
                    .find { it.id == id }

                AddExpenseScreen(
                    expense = expense,
                    viewModel = viewModel,
                    padding = padding,
                    onSave = {
                        navController.popBackStack()
                    }
                )
            }


        }
    }
}


