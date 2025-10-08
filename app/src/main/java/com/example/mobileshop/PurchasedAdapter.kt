package com.example.mobileshop

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PurchasedAdapter(
    private val items: List<Purchase>
) : RecyclerView.Adapter<PurchasedAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img)
        val name: TextView = v.findViewById(R.id.name)
        val priceQty: TextView = v.findViewById(R.id.priceQty)
        val date: TextView = v.findViewById(R.id.date)
        val total: TextView = v.findViewById(R.id.total)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(LayoutInflater.from(parent.context).inflate(R.layout.item_purchased_card, parent, false))
    }

    override fun onBindViewHolder(h: VH, position: Int) {
        val p = items[position]
        h.img.setImageResource(p.imageResId)
        h.name.text = p.name
        h.priceQty.text = "$ ${"%.2f".format(p.price)} • x${p.quantity}"
        h.date.text = p.date
        h.total.text = "Total: $ ${"%.2f".format(p.total)}"
    }

    override fun getItemCount() = items.size
}