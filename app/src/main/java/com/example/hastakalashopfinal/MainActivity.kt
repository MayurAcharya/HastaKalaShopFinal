package com.example.hastakalashopfinal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_dashboard)

        val btnAddProduct =
            findViewById<MaterialButton>(R.id.btnAddProduct)

        val btnBilling =
            findViewById<MaterialButton>(R.id.btnBilling)

        val btnAnalytics =
            findViewById<MaterialButton>(R.id.btnAnalytics)

        btnAddProduct.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddProductActivity::class.java
                )
            )
        }

        btnBilling.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    BillingActivity::class.java
                )
            )
        }

        btnAnalytics.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AnalyticsActivity::class.java
                )
            )
        }

        val btnProductList =
            findViewById<MaterialButton>(
                R.id.btnProductList
            )

        btnProductList.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProductListActivity::class.java
                )
            )
        }
    }
}