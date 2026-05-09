import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensio.domain.model.Expense
import com.example.expensio.presentation.ui.compose.ExpenseActionDialog
import com.example.expensio.presentation.viewmodel.ExpenseViewModel

@Composable
fun ExpenseScreen(
    viewModel: ExpenseViewModel,
    padding: Modifier,
    onAddClick: () -> Unit,
    onEditClick: (Expense) -> Unit
) {

    val state by viewModel.state.collectAsState()

    var selectedExpense by remember {
        mutableStateOf<Expense?>(null)
    }


    Box(modifier = padding.fillMaxSize()) {

        Column {

            Text(
                text = "Your Expenses",
                textAlign = TextAlign.Center,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontSize = 33.sp,
                fontFamily = FontFamily.Cursive,
                modifier = Modifier.padding(24.dp).fillMaxWidth()
            )

            // Total Expense Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total Expense")
                    Text(
                        text = "₹${state.expenses.sumOf { it.amount }}",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }

            // Expense List
            LazyColumn {
                items(state.expenses) { expense ->
                    ExpenseItem(expense,
                    onItemClick = {
                        selectedExpense = expense
                    })
                }
            }
        }
        selectedExpense?.let { expense ->

            ExpenseActionDialog(

                onDeleteClick = {

                    viewModel.deleteExpense(expense)

                    selectedExpense = null
                },

                onEditClick = {

//                    navController.navigate(
//                        "edit/${expense.id}"
//                    )
                    onEditClick(expense)

                    selectedExpense = null
                },

                onDismiss = {
                    viewModel.deleteExpense(expense)
                    selectedExpense = null
                }
            )
        }

        // Add Button
        FloatingActionButton(
            onClick = onAddClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = Color.Black,
            contentColor = Color.White,

            ) {
            Text("+", fontSize = 33.sp)
        }
    }
}