package com.examen.misfinanzas_t2_garcia.adapter

import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView

class GastoAdapter : ListAdapter<Gasto, GastoAdapter.GastoViewHolder>(DiffCallback()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GastoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_gasto, parent, false)
        return GastoViewHolder(view)
    }

    override fun onBindViewHolder(holder: GastoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class GastoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(gasto: Gasto) {
            // Mostrar ícono, descripción, fecha, monto
        }
    }
    class DiffCallback : DiffUtil.ItemCallback<Gasto>() {
        override fun areItemsTheSame(oldItem: Gasto, newItem: Gasto) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Gasto, newItem: Gasto) = oldItem == newItem
    }
}
