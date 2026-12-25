package utez.edu.mx.coffeecloud.view

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import utez.edu.mx.coffeecloud.R

class ProductDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // Obtener los datos del producto pasados en el Intent
        val productId = intent.getStringExtra("product_id")
        val productName = intent.getStringExtra("product_name")
        val productDescription = intent.getStringExtra("product_description")
        val productPrice = intent.getDoubleExtra("product_price", 0.0)
        val productImageUrl = intent.getStringExtra("product_image_url")

        // Referencias a los elementos de la UI
        val imageView: ImageView = findViewById(R.id.ivProductDetailImage)
        val nameTextView: TextView = findViewById(R.id.tvProductDetailName)
        val descriptionTextView: TextView = findViewById(R.id.tvProductDetailDescription)
        val priceTextView: TextView = findViewById(R.id.tvProductDetailPrice)

        // Establecer los valores en los elementos UI
        nameTextView.text = productName
        descriptionTextView.text = productDescription
        priceTextView.text = "$${productPrice}"

        // Cargar la imagen con Glide
        Glide.with(this)
            .load(productImageUrl)
            .into(imageView)
    }
}
