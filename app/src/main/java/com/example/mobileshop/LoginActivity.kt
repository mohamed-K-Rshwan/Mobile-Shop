package com.example.mobileshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val auth = FirebaseAuth.getInstance()
        val db = FirebaseFirestore.getInstance()

        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            val email = findViewById<EditText>(R.id.etLoginUsername).text.toString()
            val pass = findViewById<EditText>(R.id.etLoginPassword).text.toString()

            auth.signInWithEmailAndPassword(email, pass).addOnSuccessListener {
                val uid = auth.currentUser?.uid ?: return@addOnSuccessListener
                db.collection("users").document(uid).get().addOnSuccessListener { doc ->
                    val role = doc.getString("role") ?: "client"
                    if (role == "admin") {
                        startActivity(Intent(this, AdminProductsActivity::class.java))
                    } else {
                        startActivity(Intent(this, CustomerHomeActivity::class.java))
                    }
                    finish()
                }
            }.addOnFailureListener {
                Toast.makeText(this, "خطأ في تسجيل الدخول", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnToSignUp).setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
            finish()
        }
    }
}
