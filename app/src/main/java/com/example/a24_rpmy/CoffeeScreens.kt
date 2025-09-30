package com.example.a24_rpmy

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun CoffeeItem(
    name: String,
    space: String,
    timeWork: String,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray, shape = RoundedCornerShape(16.dp))
            .border(2.dp, Color.Black, shape = RoundedCornerShape(16.dp))
            .clickable {
                navController.navigate(AppScreen.CoffeeDetails.createRoute(name, space, timeWork))
            }
            .padding(12.dp)
    ) {
        Text(text = name, style = MaterialTheme.typography.headlineSmall)
    }
}

@Composable
fun CoffeeDetailsScreen(
    navController: NavController,
    name: String,
    space: String,
    timeWork: String
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Название: $name")
        Text(text = "Адрес: $space")
        Text(text = "Время работы: $timeWork")

        Button(onClick = { navController.popBackStack() }) {
            Text("Назад")
        }
    }
}

@Composable
fun CoffeeListScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        CoffeeItem("Кофейня 1", "ул. Пушкина, 10", "08:00 - 22:00", navController)
        Spacer(modifier = Modifier.height(8.dp))
        CoffeeItem("Кофейня 2", "пр. Ленина, 25", "09:00 - 21:00", navController)
    }
}

@Preview(showBackground = true)
@Composable
fun CoffeePreview() {
    CoffeeItem("Кофейня 1", "ул. Пушкина, 10", "08:00 - 22:00", navController = rememberNavController())
}
