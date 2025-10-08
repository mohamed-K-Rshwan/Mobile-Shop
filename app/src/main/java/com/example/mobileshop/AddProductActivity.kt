package com.example.mobileshop

import Product
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

private val AddProductActivity.catId: String
    get() {
        TODO()
    }

class AddProductActivity : AppCompatActivity() {
    private val helper = FirebaseHelper()
    private var categories = listOf<Category>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)


       val spinner = findViewById<Spinner>(R.id.spinnerCategory)
      helper.getCategories { list ->
           categories = list
           spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item,
                list.map { it.name }).apply {
               setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)       }
       }


        findViewById<Button>(R.id.btnSaveProduct).setOnClickListener {
            val name = findViewById<EditText>(R.id.etProductName).text.toString()
            val desc = findViewById<EditText>(R.id.etProductDesc).text.toString()
            val price = findViewById<EditText>(R.id.etProductPrice).text.toString().toDoubleOrNull()?:0.0
            val rate = findViewById<EditText>(R.id.etProductRate).text.toString().toFloatOrNull()?:0f
            val location = findViewById<EditText>(R.id.etProductLocation).text.toString()
            //val catId = if(categories.isNotEmpty()) categories[spinner.selectedItemPosition].id else ""

            helper.addProduct(Product("", name, desc, price, rate, location, catId)) { success ->
                if (success) Toast.makeText(this, "تم الإضافة", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        findViewById<Button>(R.id.btnCancelProduct).setOnClickListener { finish() }
    }
}