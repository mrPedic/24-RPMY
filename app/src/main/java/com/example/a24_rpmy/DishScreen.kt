package com.example.a24_rpmy

import androidx.compose.foundation.background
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
fun DishItem(
    name: String,
    description: String,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Cyan, shape = RoundedCornerShape(16.dp))
            .clickable {
                navController.navigate(AppScreen.DishDetails.createRoute(name, description))
            }
            .padding(12.dp)
    ) {
        Text(text = name, style = MaterialTheme.typography.headlineSmall)
        Text(text = description, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun DishDetailsScreen(
    navController: NavController,
    name: String,
    description: String
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Название: $name")
        Text(text = "Описание: $description")

        Button(onClick = { navController.popBackStack() }) {
            Text("Назад")
        }
    }
}

@Composable
fun DishesListScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DishItem("Борщ", "Вкусный красный суп", navController)
        Spacer(modifier = Modifier.height(8.dp))
        DishItem("Пицца", "Сырная и ароматная", navController)
    }
}

@Preview(showBackground = true)
@Composable
fun DishPreview() {
    DishItem("Борщ", "Вкусный красный суп", navController = rememberNavController())
}
