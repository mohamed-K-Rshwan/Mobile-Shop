package com.example.mobileshop

import Product
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class AdminProductsActivity : AppCompatActivity() {
    private val helper = FirebaseHelper()
    private var products = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_products)

        findViewById<Button>(R.id.btnAddProduct).setOnClickListener {
            startActivity(Intent(this, AddProductActivity::class.java))
        }

        findViewById<Button>(R.id.btnDashboard).setOnClickListener {
            startActivity(Intent(this, AdminDashboardActivity::class.java))
        }

        loadProducts()
    }

    override fun onResume() {
        super.onResume()
        loadProducts()
    }

    private fun loadProducts() {
        helper.getProducts { list ->
            products.clear()
            products.addAll(list)
            val listView = findViewById<ListView>(R.id.listProducts)
            listView.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1,
                products.map { "${it.name} - $${it.price}" })
            listView.setOnItemClickListener { _, _, pos, _ ->
                val p = products[pos]
                val intent = Intent(this, EditProductActivity::class.java).apply {
                    putExtra("id", p.id); putExtra("name", p.name)
                    putExtra("desc", p.desc); putExtra("price", p.price)
                    putExtra("rate", p.rate); putExtra("location", p.location)
                    putExtra("categoryId", p.categoryId)
                }
                startActivity(intent)
            }
        }
    }
}