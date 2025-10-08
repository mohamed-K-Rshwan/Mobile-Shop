package com.example.mobileshop

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileshop.FirebaseHelper
import com.example.mobileshop.Purchase
import com.example.mobileshop.R
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.*

class ProductDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)

        val name = intent.getStringExtra("productName")?:""
        val desc = intent.getStringExtra("productDesc")?:""
        val price = intent.getDoubleExtra("productPrice", 0.0)
        val rate = intent.getFloatExtra("productRate", 0f)
        val location = intent.getStringExtra("productLocation")?:""

        findViewById<ImageView>(R.id.imgProduct).setImageResource(android.R.drawable.ic_menu_gallery)
        findViewById<TextView>(R.id.tvName).text = name
        findViewById<TextView>(R.id.tvDesc).text = desc
        findViewById<TextView>(R.id.tvPrice).text = "$ ${"%.2f".format(price)}"
        findViewById<TextView>(R.id.tvRate).text = "Rate: $rate"
        findViewById<TextView>(R.id.tvLocation).text = location

        findViewById<Button>(R.id.btnBuy).setOnClickListener {
            val userId = FirebaseAuth.getInstance().currentUser?.uid ?: return@setOnClickListener
            val date = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
            FirebaseHelper().addPurchase(userId, Purchase(name, price, 1, date)) { success ->
                if (success) {
                    Toast.makeText(this, "تم الشراء", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}
