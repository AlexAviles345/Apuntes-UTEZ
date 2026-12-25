package mx.edu.utez.unidad2_alex

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DestinoAdapter(
    private val context: Context,
    private val destinos: List<DestinoTuristico>
) : RecyclerView.Adapter<DestinoAdapter.DestinoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinoViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_destino, parent, false)
        return DestinoViewHolder(view)
    }

    override fun onBindViewHolder(holder: DestinoViewHolder, position: Int) {
        val destino = destinos[position]
        holder.nombreDestino.text = destino.nombre
        holder.descripcionDestino.text = destino.descripcion
        holder.imagenDestino.setImageResource(destino.imagenResId)
    }

    override fun getItemCount(): Int = destinos.size

    inner class DestinoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagenDestino: ImageView = itemView.findViewById(R.id.image_destino)
        val nombreDestino: TextView = itemView.findViewById(R.id.nombre_destino)
        val descripcionDestino: TextView = itemView.findViewById(R.id.descripcion_destino)
    }
}
