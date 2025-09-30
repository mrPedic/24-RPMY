package com.example.a24_rpmy

sealed class AppScreen(val route: String) {
    object Main : AppScreen("main")

    object DishesList : AppScreen("dishes-list")
    object CoffeeList : AppScreen("coffee-list")

    object DishDetails : AppScreen("dish-details/{name}/{description}") {
        fun createRoute(name: String, description: String) = "dish-details/$name/$description"
    }

    object CoffeeDetails : AppScreen("coffee-details/{name}/{space}/{timeWork}") {
        fun createRoute(name: String, space: String, timeWork: String) =
            "coffee-details/$name/$space/$timeWork"
    }
}
