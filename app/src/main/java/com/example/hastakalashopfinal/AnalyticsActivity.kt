package com.example.hastakalashopfinal

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class AnalyticsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_analytics)

        val tvTotalProducts =
            findViewById<TextView>(R.id.tvTotalProducts)

        val tvRevenue =
            findViewById<TextView>(R.id.tvRevenue)

        val tvBestSeller =
            findViewById<TextView>(R.id.tvBestSeller)

        val tvLowStock =
            findViewById<TextView>(R.id.tvLowStock)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "hasta_kala_db"
        ).build()

        lifecycleScope.launch {

            val products =
                database.productDao().getAllProducts()

            // Total Products
            val totalProducts =
                products.size

            // Revenue
            var revenue = 0.0

            products.forEach {

                revenue +=
                    it.soldCount * it.price
            }

            // Best Seller
            val bestSeller =
                products.maxByOrNull { it.soldCount }

            // Low Stock
            val lowStockProducts =
                products.filter { it.quantity < 5 }

            runOnUiThread {

                tvTotalProducts.text =
                    "Total Products: $totalProducts"

                tvRevenue.text =
                    "Revenue: ₹$revenue"

                tvBestSeller.text =
                    "Best Seller: ${bestSeller?.productName}"

                tvLowStock.text =
                    "Low Stock: ${
                        lowStockProducts.joinToString {
                            it.productName
                        }
                    }"
            }
        }
    }
}