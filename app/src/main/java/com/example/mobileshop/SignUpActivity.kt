package com.example.mobileshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val auth = FirebaseAuth.getInstance()
        val db = FirebaseFirestore.getInstance()

        findViewById<Button>(R.id.btnSignUp).setOnClickListener {
            val email = findViewById<EditText>(R.id.etEmail).text.toString()
            val pass = findViewById<EditText>(R.id.etPassword).text.toString()

            auth.createUserWithEmailAndPassword(email, pass).addOnSuccessListener {
                val uid = auth.currentUser?.uid ?: return@addOnSuccessListener
                db.collection("users").document(uid).set(mapOf(
                    "userId" to uid, "email" to email, "role" to "client"
                )).addOnSuccessListener {
                    startActivity(Intent(this, CustomerHomeActivity::class.java))
                    finish()
                }
            }.addOnFailureListener {
                Toast.makeText(this, "خطأ: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnToLogin).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
