package com.example.mobileshop

import Product
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CustomerHomeActivity : AppCompatActivity() {
    private val helper = FirebaseHelper()
    private var allProducts = listOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_customer_home)

        val rvProducts = findViewById<RecyclerView>(R.id.rvProducts)
        rvProducts.layoutManager = LinearLayoutManager(this)

        // تحميل المنتجات
        loadProducts(rvProducts)

        // البحث
        findViewById<Button>(R.id.btnSearch).setOnClickListener {
            val query = findViewById<EditText>(R.id.etSearch).text.toString().lowercase()
            if (query.isEmpty()) {
                loadProducts(rvProducts)
            } else {
                val filtered = allProducts.filter {
                    it.name.lowercase().contains(query) ||
                            it.price.toString().contains(query) ||
                            it.rate.toString().contains(query)
                }
                rvProducts.adapter = ProductAdapter(this, filtered)
            }
        }

        // المشتريات السابقة
        findViewById<Button>(R.id.btnViewCart).setOnClickListener {
            startActivity(Intent(this, PurchasedProductsActivity::class.java))
        }

        // البروفايل
        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun loadProducts(rv: RecyclerView) {
        helper.getProducts { products ->
            allProducts = products
            rv.adapter = ProductAdapter(this, products)
        }
    }
}