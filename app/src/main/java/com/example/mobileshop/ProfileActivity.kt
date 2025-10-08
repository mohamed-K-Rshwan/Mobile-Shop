package com.example.mobileshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val auth = FirebaseAuth.getInstance()
        val db = FirebaseFirestore.getInstance()
        val userId = auth.currentUser?.uid ?: return

        val tvEmail = findViewById<TextView>(R.id.tvProfileEmail)
        val etName = findViewById<EditText>(R.id.etProfileName)
        val etPhone = findViewById<EditText>(R.id.etProfilePhone)
        val etAddress = findViewById<EditText>(R.id.etProfileAddress)

        // تحميل البيانات
        db.collection("users").document(userId).get().addOnSuccessListener { doc ->
            tvEmail.text = doc.getString("email")?:""
            etName.setText(doc.getString("name")?:"")
            etPhone.setText(doc.getString("phone")?:"")
            etAddress.setText(doc.getString("address")?:"")
        }

        // حفظ
        findViewById<Button>(R.id.btnSaveProfile).setOnClickListener {
            db.collection("users").document(userId).update(mapOf(
                "name" to etName.text.toString(),
                "phone" to etPhone.text.toString(),
                "address" to etAddress.text.toString()
            ) as Map<String, Any>).addOnSuccessListener {
                Toast.makeText(this, "تم الحفظ", Toast.LENGTH_SHORT).show()
            }
        }

        // تسجيل الخروج
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
