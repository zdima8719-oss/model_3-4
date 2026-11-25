package com.example.model_3_4

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CounterScreen(

    counterViewModel:CounterViewModel= viewModel()
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Счетчик: ${counterViewModel.count}",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(24.dp))


        Button(
            onClick = { counterViewModel.increment() }
        ) {
            Text("Увеличить на 1")
        }
    }
}