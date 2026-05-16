package com.example.hastakalashopfinal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class AddProductActivity : AppCompatActivity() {

    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_product)

        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "hasta_kala_db"
        ).build()

        val etProductName =
            findViewById<EditText>(R.id.etProductName)

        val etColor =
            findViewById<EditText>(R.id.etColor)

        val etQuantity =
            findViewById<EditText>(R.id.etQuantity)

        val etPrice =
            findViewById<EditText>(R.id.etPrice)

        val btnSaveProduct =
            findViewById<Button>(R.id.btnSaveProduct)

        btnSaveProduct.setOnClickListener {

            val productName =
                etProductName.text.toString()

            val color =
                etColor.text.toString()

            val quantityText =
                etQuantity.text.toString()

            val priceText =
                etPrice.text.toString()

            if (
                productName.isEmpty() ||
                color.isEmpty() ||
                quantityText.isEmpty() ||
                priceText.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val product = Product(
                productName = productName,
                color = color,
                quantity = quantityText.toInt(),
                price = priceText.toDouble()
            )

            lifecycleScope.launch {

                database.productDao()
                    .insertProduct(product)

                runOnUiThread {

                    Toast.makeText(
                        this@AddProductActivity,
                        "Product Saved",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
            }
        }
    }
}