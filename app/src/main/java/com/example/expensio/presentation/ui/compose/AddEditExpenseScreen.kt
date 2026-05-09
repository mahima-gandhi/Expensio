package com.example.expensio.presentation.ui.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensio.domain.model.Expense
import com.example.expensio.presentation.viewmodel.ExpenseViewModel

@Composable
fun AddExpenseScreen(
    expense: Expense? = null,
    viewModel: ExpenseViewModel,
    padding: Modifier,
    onSave: (Expense) -> Unit
) {
    var title by remember {
        mutableStateOf(expense?.title ?: "")
    }

    var amount by remember {
        mutableStateOf(expense?.amount?.toString() ?: "")
    }

    var category by remember {
        mutableStateOf(expense?.category ?: "")
    }

    Column(modifier = padding) {

        Text(
            text = if (expense == null) "Add Expense"
            else "Edit Expense",
            textAlign = TextAlign.Center,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontSize = 33.sp,
            fontFamily = FontFamily.Cursive,
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
        )

        TextField(
            value = title,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 24.dp),
            onValueChange = { title = it },
            label = { Text("Title") })

        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 24.dp),
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") })

        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, top = 24.dp),
            value = category,
            onValueChange = { category = it },
            label = { Text("Category") })

        Button(onClick = {
            val expenseData  = Expense(
                id = expense?.id ?: 0,
                title = title,
                amount = amount.toDoubleOrNull() ?: 0.0,
                category = category,
                date = System.currentTimeMillis()
            )

            if (expense == null) {
                viewModel.addExpense(expenseData )
            } else {
                viewModel.updateExpense(expenseData )
            }
            onSave(expenseData)
        },
            shape = RoundedCornerShape(16.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black // 👈 background color
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
        ) {
            Text(text = if (expense == null) "Save"
            else "Update")
        }
    }
}