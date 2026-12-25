package utez.edu.mx.coffeecloud.view

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import utez.edu.mx.coffeecloud.R
import utez.edu.mx.coffeecloud.adapter.ProductAdapter
import utez.edu.mx.coffeecloud.model.CartItem
import utez.edu.mx.coffeecloud.model.Product


class MainActivity : AppCompatActivity () {

    private lateinit var cartItemCountTextView: TextView
    private val cartItems = mutableListOf<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Inicializamos el TextView para mostrar el contador
        cartItemCountTextView = findViewById(R.id.cartItemCountTextView)

        // Lista de productos de ejemplo
        val productList = listOf(
            Product("1", "Café americano", "Un café clásico y fuerte", 30.0,
                "https://cdn.milenio.com/uploads/media/2019/10/01/cafe-americano-shutterstock_0_1_958_596.jpg" ),
            Product("2", "Latte", "Café con leche y espumosa", 50.0,
                "https://cdn7.kiwilimon.com/recetaimagen/36986/640x426/46349.jpg.webp" ),
            Product("3", "Capuchino", "Delicioso café con espuma y leche", 60.0,
                "https://www.elglobo.com.mx/cdn/shop/products/cappuccino-1_1000x.jpg?v=1618806745" )
        )

        // Configurar el RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.rvMenu)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ProductAdapter(productList) { product ->
            onProductClicked(product)
        }
    }

    private fun onProductClicked(product: Product) {
        // Buscar si el producto ya está en el carrito
        val existingItem = cartItems.find { it.product.id == product.id }

        if (existingItem != null) {
            // Si el producto ya está en el carrito, aumentamos la cantidad
            existingItem.quantity++
        } else {
            // Si el producto no está en el carrito, lo agregamos con cantidad 1
            cartItems.add(CartItem(product, 1))
        }

        // Actualizar la vista del carrito (por ejemplo, el número de productos en el icono)
        updateCartUI()
    }

    private fun updateCartUI() {
        // Actualizar el número de elementos en el carrito
        val cartItemCount = cartItems.sumOf { it.quantity }
        cartItemCountTextView.text = cartItemCount.toString()
    }


}