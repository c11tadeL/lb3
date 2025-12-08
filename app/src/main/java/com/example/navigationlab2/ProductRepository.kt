package com.example.navigationlab2

class ProductRepository {

    fun getCategories(): List<Category> {
        return listOf(
            Category(
                id = 1,
                name = "Фрукти",
                icon = "🍎",
                products = listOf(
                    Product(1, "Яблуко", 20.0, "🍏"),
                    Product(2, "Банан", 32.0, "🍌"),
                    Product(3, "Груша", 27.0, "🍐"),
                )
            ),
            Category(
                id = 2,
                name = "Овочі",
                icon = "🥕",
                products = listOf(
                    Product(4, "Морква", 14.0, "🥕"),
                    Product(5, "Картопля", 10.0, "🥔"),
                    Product(6, "Буряк", 18.0, "🫐"),
                )
            ),
            Category(
                id = 3,
                name = "Напої",
                icon = "🥤",
                products = listOf(
                    Product(7, "Кола", 40.0, "🥤"),
                    Product(8, "Сік", 35.0, "🧃"),
                )
            )
        )
    }

    fun getPromotions(): List<Promotion> {
        return listOf(
            Promotion(1, "Літній розпродаж!", "Знижка на всі фрукти", 15, "🔥"),
            Promotion(2, "Акція тижня", "Овочі за пів ціни", 50, "⭐"),
            Promotion(3, "Бонус", "Купи 2 - отримай 1 у подарунок", 33, "🎁")
        )
    }
}