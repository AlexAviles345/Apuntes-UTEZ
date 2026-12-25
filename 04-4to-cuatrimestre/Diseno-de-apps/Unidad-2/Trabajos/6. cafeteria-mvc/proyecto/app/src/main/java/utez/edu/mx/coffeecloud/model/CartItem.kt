package utez.edu.mx.coffeecloud.model

data class CartItem(
    val product: Product,
    var quantity: Int = 1
)