package utez.edu.mx.coffeecloud.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import utez.edu.mx.coffeecloud.R
import utez.edu.mx.coffeecloud.model.CartItem

class CartAdapter(
    private val cartItems: List<CartItem>,
    private val onQuantityChange: (CartItem, Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productName: TextView = itemView.findViewById(R.id.tvCartItemName)
        val productPrice: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        val quantity: TextView = itemView.findViewById(R.id.tvCartItemQuantity)

        init {
            itemView.findViewById<Button>(R.id.btnIncreaseQuantity).setOnClickListener {
                val item = cartItems[adapterPosition]
                onQuantityChange(item, item.quantity + 1)
            }
            itemView.findViewById<Button>(R.id.btnDecreaseQuantity).setOnClickListener {
                val item = cartItems[adapterPosition]
                if (item.quantity > 1) {
                    onQuantityChange(item, item.quantity - 1)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]
        holder.productName.text = item.product.name
        holder.productPrice.text = "$${item.product.price * item.quantity}"
        holder.quantity.text = "x${item.quantity}"
    }

    override fun getItemCount(): Int {
        return cartItems.size
    }
}
