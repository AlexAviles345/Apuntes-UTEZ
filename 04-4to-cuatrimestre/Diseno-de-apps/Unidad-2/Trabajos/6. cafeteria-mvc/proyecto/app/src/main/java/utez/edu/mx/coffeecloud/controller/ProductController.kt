package utez.edu.mx.coffeecloud.controller

import utez.edu.mx.coffeecloud.model.Product

class ProductController {
    fun getProducts(): List<Product> {
        // Aquí puedes conectar con Firebase y devolver una lista de productos.
        return listOf(
            Product("1", "Latte", "Café con leche espumada", 50.0, ""),
            Product("2", "Espresso", "Café concentrado", 30.0, "")
        )
    }
}