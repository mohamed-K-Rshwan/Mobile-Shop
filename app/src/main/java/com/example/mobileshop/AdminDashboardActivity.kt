package com.example.mobileshop

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AdminDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        val helper = FirebaseHelper()

        // عدد المنتجات
        helper.getProducts { products ->
            findViewById<TextView>(R.id.tvTotalProducts).text = "عدد المنتجات: ${products.size}"
        }

        // المشتريات
        helper.getAllPurchases { purchases ->
            findViewById<TextView>(R.id.tvTotalProducts).text = "عدد الطلبات: ${purchases.size}"
            findViewById<TextView>(R.id.tvTotalRevenue).text =
                "الإيرادات: $ ${"%.2f".format(purchases.sumOf { it.total })}"

            findViewById<RecyclerView>(R.id.tvTotalProducts).apply {
                layoutManager = LinearLayoutManager(this@AdminDashboardActivity)
                adapter = PurchasedAdapter(purchases)
            }
        }
    }
}