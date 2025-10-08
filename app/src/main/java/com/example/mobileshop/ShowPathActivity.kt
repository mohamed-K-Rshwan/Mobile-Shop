package com.example.mobileshop

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ShowPathActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show_path)

        val productLocation = intent.getStringExtra("productLocation")?:""

        findViewById<Button>(R.id.btnShowPath).setOnClickListener {
            val userLoc = findViewById<EditText>(R.id.etUserLocation).text.toString()
            if (userLoc.isEmpty()) {
                Toast.makeText(this, "أدخل موقعك", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val uri = Uri.parse("https://www.google.com/maps/dir/?api=1&origin=${Uri.encode(userLoc)}&destination=${Uri.encode(productLocation)}")
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                setPackage("com.google.android.apps.maps")
            }
            try {
                startActivity(intent)
            } catch (e: Exception) {
                startActivity(Intent(Intent.ACTION_VIEW, uri))
            }
        }
    }
}
