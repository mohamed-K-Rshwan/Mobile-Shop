package com.example.mobileshop

import Product
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProductActivity : AppCompatActivity() {
    private val helper = FirebaseHelper()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_product)

        val id = intent.getStringExtra("id")?:""
        findViewById<EditText>(R.id.etProductNameEdit).setText(intent.getStringExtra("name"))
        findViewById<EditText>(R.id.etProductDescEdit).setText(intent.getStringExtra("desc"))
        findViewById<EditText>(R.id.etProductPriceEdit).setText(intent.getDoubleExtra("price",0.0).toString())
        findViewById<EditText>(R.id.etProductRateEdit).setText(intent.getFloatExtra("rate",0f).toString())
        findViewById<EditText>(R.id.etProductLocationEdit).setText(intent.getStringExtra("location"))

        findViewById<Button>(R.id.btnUpdateProduct).setOnClickListener {
            val p = Product(id,
                findViewById<EditText>(R.id.etProductNameEdit).text.toString(),
                findViewById<EditText>(R.id.etProductDescEdit).text.toString(),
                findViewById<EditText>(R.id.etProductPriceEdit).text.toString().toDoubleOrNull()?:0.0,
                findViewById<EditText>(R.id.etProductRateEdit).text.toString().toFloatOrNull()?:0f,
                findViewById<EditText>(R.id.etProductLocationEdit).text.toString(),
                intent.getStringExtra("categoryId")?:"")
            helper.updateProduct(id, p) { if(it) { Toast.makeText(this,"تم",Toast.LENGTH_SHORT).show(); finish() } }
        }

        findViewById<Button>(R.id.btnDeleteProduct).setOnClickListener {
            helper.deleteProduct(id) { if(it) { Toast.makeText(this,"تم الحذف",Toast.LENGTH_SHORT).show(); finish() } }
        }

        findViewById<Button>(R.id.btnCancelEditProd).setOnClickListener { finish() }
    }
}
