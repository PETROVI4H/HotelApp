package com.hotel.app.data.model

data class MenuItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val category: FoodCategory,
    val weight: Int
)

enum class FoodCategory(val displayName: String) {
    BREAKFAST("Завтраки"),
    SOUP("Супы"),
    MAIN_COURSE("Основные"),
    SALAD("Салаты"),
    DESSERT("Десерты"),
    DRINK("Напитки")
}
