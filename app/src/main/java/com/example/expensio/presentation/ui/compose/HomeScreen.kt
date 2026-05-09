package com.example.expensio.presentation.ui.compose

import com.example.expensio.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.expensio.presentation.viewmodel.ExpenseViewModel

@Composable
fun HomeScreen(
    viewModel: ExpenseViewModel,
    padding: Modifier,
    navController: NavHostController,
    onStartedClick: () -> Unit
) {
    Box( modifier = Modifier.fillMaxSize())
    {
        //BackgroundImage
        Image(
            painter = painterResource(R.drawable.bg_expense),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize())

        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))

        // 🔹 Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp, end = 24.dp, bottom = 30.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    onStartedClick()
                },
                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black // 👈 background color
                ),

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)   // 👈 outer padding
            ) {
                Text(
                    text = "Get Started",
                    fontSize = 28.sp,
                    color = Color.White,
                    modifier = Modifier.padding(10.dp),
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.padding(20.dp))
    }
}
}