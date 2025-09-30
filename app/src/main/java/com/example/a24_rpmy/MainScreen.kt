package com.example.a24_rpmy

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun MainScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            modifier = Modifier
                .padding(vertical = 10.dp)
                .size(width = 120.dp, height = 40.dp),
            onClick = { navController.navigate(AppScreen.DishesList.route) }
        ) {
            Text("Меню")
        }
        Button(
            modifier = Modifier
                .padding(vertical = 10.dp)
                .size(width = 120.dp, height = 40.dp),
            onClick = { navController.navigate(AppScreen.CoffeeList.route) }
        ) {
            Text("Кофейни")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen(navController = rememberNavController())
}
