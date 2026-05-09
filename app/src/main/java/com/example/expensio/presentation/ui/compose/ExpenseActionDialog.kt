package com.example.expensio.presentation.ui.compose

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun ExpenseActionDialog(
    onDeleteClick: () -> Unit,
    onEditClick: () -> Unit,
    onDismiss: () -> Unit
) {

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {
            Text("Expense Action")
        },

        text = {
            Text("Choose what you want to do")
        },

        confirmButton = {

            TextButton(
                onClick = onDeleteClick
            ) {
                Text("Delete")
            }
        },

        dismissButton = {

            TextButton(
                onClick = onEditClick
            ) {
                Text("Edit")
            }
        }
    )
}