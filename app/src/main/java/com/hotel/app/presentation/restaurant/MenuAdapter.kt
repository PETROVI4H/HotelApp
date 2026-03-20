package com.hotel.app.presentation.restaurant

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hotel.app.R
import com.hotel.app.data.model.MenuItem

class MenuAdapter(
    private var items: List<MenuItem>,
    private val onOrderClick: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    inner class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView        = itemView.findViewById(R.id.tvDishName)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDishDescription)
        val tvWeight: TextView      = itemView.findViewById(R.id.tvDishWeight)
        val tvPrice: TextView       = itemView.findViewById(R.id.tvDishPrice)
        val btnOrder: Button        = itemView.findViewById(R.id.btnOrderDish)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu_dish, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = items[position]
        holder.tvName.text        = item.name
        holder.tvDescription.text = item.description
        holder.tvWeight.text      = "${item.weight} г"
        holder.tvPrice.text       = "${item.price} ₽"

        holder.btnOrder.setOnClickListener {
            onOrderClick(item)
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateItems(newItems: List<MenuItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
