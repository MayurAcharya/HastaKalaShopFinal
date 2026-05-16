package com.example.hastakalashopfinal

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import kotlinx.coroutines.launch

class ProductListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_product_list)

        val recyclerProducts =
            findViewById<RecyclerView>(
                R.id.recyclerProducts
            )

        recyclerProducts.layoutManager =
            LinearLayoutManager(this)

        recyclerProducts.setHasFixedSize(true)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "hasta_kala_db"
        ).build()

        lifecycleScope.launch {

            val products =
                database.productDao().getAllProducts()

            runOnUiThread {

                recyclerProducts.adapter =
                    ProductAdapter(products)
            }
        }
    }
}