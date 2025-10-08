package com.example.mobileshop

import Product
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private val context: Context,
    private val items: List<Product>
) : RecyclerView.Adapter<ProductAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img)
        val name: TextView = v.findViewById(R.id.name)
        val desc: TextView = v.findViewById(R.id.desc)
        val price: TextView = v.findViewById(R.id.price)
        val rate: RatingBar = v.findViewById(R.id.rate)
        val btnLocation: ImageButton = v.findViewById(R.id.btnLocation)
        val btnCart: Button = v.findViewById(R.id.btnCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(LayoutInflater.from(parent.context).inflate(R.layout.item_product_card, parent, false))
    }

    override fun onBindViewHolder(h: VH, position: Int) {
        val p = items[position]
        h.img.setImageResource(android.R.drawable.ic_menu_gallery)
        h.name.text = p.name
        h.desc.text = p.desc
        h.price.text = "$ ${"%.2f".format(p.price)}"
        h.rate.rating = p.rate

        // الموقع
        h.btnLocation.setOnClickListener {
            if (p.location.isNotEmpty()) {
                val uri = Uri.parse("geo:0,0?q=${Uri.encode(p.location)}")
                val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                    setPackage("com.google.android.apps.maps")
                }
                try {
                    context.startActivity(intent)
                } catch (e: Exception) {
                    context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                }
            }
        }

        // زر الشراء
        h.btnCart.setOnClickListener {
            val intent = Intent(context, ShowPathActivity::class.java)
            intent.putExtra("productLocation", p.location)
            context.startActivity(intent)
        }

        // فتح التفاصيل
        h.itemView.setOnClickListener {
            val intent = Intent(context, ProductDetailsActivity::class.java)
            intent.putExtra("productName", p.name)
            intent.putExtra("productDesc", p.desc)
            intent.putExtra("productPrice", p.price)
            intent.putExtra("productRate", p.rate)
            intent.putExtra("productLocation", p.location)
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = items.size
}