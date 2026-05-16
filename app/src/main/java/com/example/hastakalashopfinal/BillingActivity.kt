package com.example.hastakalashopfinal

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class BillingActivity : AppCompatActivity() {

    private lateinit var database: AppDatabase

    private var products = listOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_billing)

        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "hasta_kala_db"
        ).build()

        val spinnerProducts =
            findViewById<Spinner>(R.id.spinnerProducts)

        val tvColor =
            findViewById<TextView>(R.id.tvColor)

        val etQuantity =
            findViewById<EditText>(R.id.etQuantity)

        val btnGenerateBill =
            findViewById<Button>(R.id.btnGenerateBill)

        val tvBill =
            findViewById<TextView>(R.id.tvBill)

        lifecycleScope.launch {

            products =
                database.productDao().getAllProducts()

            val productNames =
                products.map { it.productName }

            val adapter = ArrayAdapter(
                this@BillingActivity,
                android.R.layout.simple_spinner_dropdown_item,
                productNames
            )

            spinnerProducts.adapter = adapter

            spinnerProducts.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {

                    override fun onItemSelected(
                        parent: AdapterView<*>?,
                        view: View?,
                        position: Int,
                        id: Long
                    ) {

                        val selectedProduct =
                            products[position]

                        tvColor.text =
                            "Color: ${selectedProduct.color}"
                    }

                    override fun onNothingSelected(parent: AdapterView<*>?) {

                    }
                }
        }

        btnGenerateBill.setOnClickListener {

            if (products.isEmpty()) {

                Toast.makeText(
                    this,
                    "No Products Available",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val quantityText =
                etQuantity.text.toString()

            if (quantityText.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter Quantity",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val quantity =
                quantityText.toInt()

            val selectedPosition =
                spinnerProducts.selectedItemPosition

            val selectedProduct =
                products[selectedPosition]

            if (quantity > selectedProduct.quantity) {

                Toast.makeText(
                    this,
                    "Insufficient Stock",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val totalBill =
                quantity * selectedProduct.price

            selectedProduct.quantity =
                selectedProduct.quantity - quantity

            selectedProduct.soldCount =
                selectedProduct.soldCount + quantity

            lifecycleScope.launch {

                database.productDao()
                    .updateProduct(selectedProduct)
            }

            tvBill.text =
                "Total Bill = ₹$totalBill"
        }
    }
}