package utez.edu.mx.coffeecloud.controller

import utez.edu.mx.coffeecloud.model.Order
import utez.edu.mx.coffeecloud.model.Product

class OrderController {
    fun createOrder(products: List<Product>, userId: String): Order {
        val totalPrice = products.sumOf { it.price }
        return Order("order123", products, totalPrice, userId, "Pending")
    }
}