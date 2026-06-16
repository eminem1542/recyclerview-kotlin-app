package com.example.recyclerviewapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ComponenteAdapter(private val listaComponentes: List<Component>) :
    RecyclerView.Adapter<ComponenteAdapter.ComponenteViewHolder>() {

    // El ViewHolder es el encargado de "buscar" las vistas del XML item_layout
    class ComponenteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtCategoria: TextView = itemView.findViewById(R.id.textViewCategoria)
        val txtTitulo: TextView = itemView.findViewById(R.id.textViewTitulo)
        val txtDescripcion: TextView = itemView.findViewById(R.id.textViewDescripcion)
    }

    // Se ejecuta para crear la estructura visual de la tarjeta
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComponenteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_layout, parent, false)
        return ComponenteViewHolder(view)
    }

    // Vincula los datos del objeto específico con los TextViews correspondientes
    override fun onBindViewHolder(holder: ComponenteViewHolder, position: Int) {
        val componente = listaComponentes[position]
        holder.txtCategoria.text = componente.categoria
        holder.txtTitulo.text = componente.titulo
        holder.txtDescripcion.text = componente.descripcion
    }

    // Indica cuántos elementos se van a renderizar
    override fun getItemCount(): Int = listaComponentes.size
}