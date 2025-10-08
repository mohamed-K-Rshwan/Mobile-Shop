package com.example.mobileshop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class PurchasedProductsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_purchased_products)

        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: return

        FirebaseHelper().getUserPurchases(userId) { purchases ->
            findViewById<RecyclerView>(R.id.rvPurchased).apply {
                layoutManager = LinearLayoutManager(this@PurchasedProductsActivity)
                adapter = PurchasedAdapter(purchases)
            }
        }
    }
}
