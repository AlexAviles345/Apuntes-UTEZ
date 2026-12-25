package utez.edu.mx.coffeecloud.model

data class Order(
    val orderId: String,
    val products: List<Product>,
    val totalPrice: Double,
    val userId: String,
    val status: String
)